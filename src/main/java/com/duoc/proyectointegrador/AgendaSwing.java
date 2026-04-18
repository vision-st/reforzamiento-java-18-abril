package com.duoc.proyectointegrador;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class AgendaSwing extends JFrame {
    private final JTextField txtNombre   = new JTextField(20);
    private final JTextField txtTelefono = new JTextField(20);
    private final JTextField txtEmail    = new JTextField(20);
    private final JTextArea  areaLista   = new JTextArea(15, 40);
    private final JButton btnAgregar = new JButton("Agregar");
    private final JButton btnMostrar = new JButton("Mostrar");
    private final JButton btnGuardar = new JButton("Guardar");
    private final JButton btnCargar  = new JButton("Cargar");
    private final JButton btnLimpiar = new JButton("Limpiar");
    private final JButton btnSalir   = new JButton("Salir");
    private final List<Contacto> contactos = new ArrayList<>();
    private static final String NOMBRE_ARCHIVO = "contactos.txt";

    public AgendaSwing() {
        super("Agenda de Contactos");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // NORTE: formulario en GridLayout 3x2
        JPanel form = new JPanel(new GridLayout(3, 2, 5, 5));
        form.setBorder(BorderFactory.createTitledBorder("Datos del Contacto"));
        form.add(new JLabel("Nombre:"));   form.add(txtNombre);
        form.add(new JLabel("Teléfono:")); form.add(txtTelefono);
        form.add(new JLabel("Email:"));    form.add(txtEmail);

        // CENTRO: JTextArea con scroll
        areaLista.setEditable(false);
        areaLista.setFont(new Font("Monospaced", Font.PLAIN, 13));
        JScrollPane scroll = new JScrollPane(areaLista);
        scroll.setBorder(BorderFactory.createTitledBorder("Lista de Contactos"));

        // SUR: botones en FlowLayout
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 8));
        botones.add(btnAgregar); botones.add(btnMostrar);
        botones.add(btnGuardar); botones.add(btnCargar);
        botones.add(btnLimpiar); botones.add(btnSalir);

        add(form,    BorderLayout.NORTH);
        add(scroll,  BorderLayout.CENTER);
        add(botones, BorderLayout.SOUTH);

        registrarEventos();

        // Cierre con confirmación de guardado
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                int op = JOptionPane.showConfirmDialog(AgendaSwing.this,
                        "¿Desea guardar los contactos antes de salir?",
                        "Confirmar salida", JOptionPane.YES_NO_CANCEL_OPTION);
                if (op == JOptionPane.YES_OPTION) { guardarEnArchivo(); System.exit(0); }
                else if (op == JOptionPane.NO_OPTION) { System.exit(0); }
            }
        });
    }

    private void registrarEventos() {
        // Clase anónima para mostrar ambos estilos
        btnAgregar.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) { agregarContacto(); }
        });
        // Resto con lambdas
        btnMostrar.addActionListener(e -> mostrarContactos());
        btnGuardar.addActionListener(e -> guardarEnArchivo());
        btnCargar .addActionListener(e -> cargarDesdeArchivo());
        btnLimpiar.addActionListener(e -> limpiarFormulario());
        btnSalir  .addActionListener(e ->
                dispatchEvent(new WindowEvent(this, WindowEvent.WINDOW_CLOSING)));
    }

    private void agregarContacto() {
        String n = txtNombre.getText().trim();
        String t = txtTelefono.getText().trim();
        String e = txtEmail.getText().trim();
        if (n.isEmpty() || t.isEmpty() || e.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.",
                    "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (n.contains(";") || t.contains(";") || e.contains(";")) {
            JOptionPane.showMessageDialog(this, "No se permite ';' en los campos.",
                    "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }
        contactos.add(new Contacto(n, t, e));
        limpiarFormulario();
        mostrarContactos();
    }

    private void mostrarContactos() {
        if (contactos.isEmpty()) { areaLista.setText("(Sin contactos)"); return; }
        StringBuilder sb = new StringBuilder();
        sb.append("Total: ").append(contactos.size()).append(" contacto(s)\n");
        sb.append("---------------------------------------\n");
        int i = 1;
        for (Contacto c : contactos) sb.append(i++).append(". ").append(c).append("\n");
        areaLista.setText(sb.toString());
    }

    private void guardarEnArchivo() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(NOMBRE_ARCHIVO))) {
            for (Contacto c : contactos) { bw.write(c.aLineaCSV()); bw.newLine(); }
            JOptionPane.showMessageDialog(this,
                    "Guardados " + contactos.size() + " contactos.",
                    "Guardado", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error al guardar:\n" + ex.getMessage(),
                    "Error de E/S", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cargarDesdeArchivo() {
        File archivo = new File(NOMBRE_ARCHIVO);
        if (!archivo.exists()) {
            JOptionPane.showMessageDialog(this, "El archivo no existe aún.",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        List<Contacto> nuevos = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                linea = linea.trim();
                if (linea.isEmpty()) continue;
                String[] p = linea.split(";");
                if (p.length == 3) nuevos.add(new Contacto(p[0], p[1], p[2]));
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error al leer:\n" + ex.getMessage(),
                    "Error de E/S", JOptionPane.ERROR_MESSAGE);
            return;
        }
        contactos.clear();
        contactos.addAll(nuevos);
        mostrarContactos();
        JOptionPane.showMessageDialog(this, "Cargados " + nuevos.size() + " contactos.",
                "Carga completa", JOptionPane.INFORMATION_MESSAGE);
    }

    private void limpiarFormulario() {
        txtNombre.setText(""); txtTelefono.setText(""); txtEmail.setText("");
        txtNombre.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AgendaSwing().setVisible(true));
    }
}