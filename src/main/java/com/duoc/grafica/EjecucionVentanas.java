package com.duoc.grafica;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EjecucionVentanas {

    public void ejecutarVentanaSimple(){
        JFrame ventana = new JFrame("La primera ventana"); // titulo
        ventana.setSize(400,300);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // cerrar app
        ventana.setLocationRelativeTo(null); // centrar
        ventana.setVisible(true);
    }

    public void ejecutarVentanaConPanel() {
        JFrame ventana = new JFrame("Ejemplo de panel");
        ventana.setSize(400, 300);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // cerrar app
        ventana.setLocationRelativeTo(null); // centrar

        JPanel panel = new JPanel();
        panel.setBackground(Color.ORANGE);

        JLabel etiqueta = new JLabel("Bienvenido a las pantallas");
        JButton boton = new JButton("Aceptar");

        panel.add(etiqueta);
        panel.add(boton);
        ventana.add(panel);
        ventana.setVisible(true);

    }

    public void ejecutarVentanaConPanelyEvento() {
        JFrame ventana = new JFrame("Ejemplo de panel");
        ventana.setSize(400, 300);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // cerrar app
        ventana.setLocationRelativeTo(null); // centrar

        JPanel panel = new JPanel();
        panel.setBackground(Color.ORANGE);

        JLabel etiqueta = new JLabel("Bienvenido a las pantallas");

        JButton boton = new JButton("Aceptar");
        boton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(ventana,"Me apretaste !!");
            }
        });

        JButton botonAvazado = new JButton("Aceptar Avanzado");
        botonAvazado.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(ventana,"Soy Avanzado !!");
            }
        });

        //con lambda
        JButton botonLamnda = new JButton("Soy mas moderno");
        botonLamnda.addActionListener( e -> JOptionPane.showMessageDialog(ventana,"wena") );

        panel.add(etiqueta);
        panel.add(boton);
        panel.add(botonAvazado);
        panel.add(botonLamnda);
        ventana.add(panel);
        ventana.setVisible(true);
    }

    public void ejecutarVentanaConPanelIgnacio() {
        JFrame ventana = new JFrame("Ventana con Panel"); //titulo
        ventana.setSize(600, 400); //resolucion ventana
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  //cerrar app
        ventana.setLocationRelativeTo(null); //centrar

        JPanel panel = new JPanel();
        panel.setBackground(Color.green);
        JLabel etiqueta = new JLabel("Bienvenido a las pantallas");

        JButton boton = new JButton("Apretame");
        boton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(ventana, "Has apretado el boton");
            }
        });

        JButton botonAvanzado = new JButton("Apretame avanzadamente");
        botonAvanzado.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(ventana,"Apretaste el boton avanzado");
            }
        });
        panel.add(etiqueta);
        panel.add(boton);
        panel.add(botonAvanzado);
        ventana.add(panel);
        ventana.setVisible(true);
    }

    public void ejecutarVentanaConPanelMax(){
        JFrame ventana = new JFrame("Ejemplo de panel");
        ventana.setSize(350, 300);//configurar tamaño ventana
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//cerra presionando x
        ventana.setLocationRelativeTo(null);//centrar ventana

        //Area donde ubicamos los componentes
        JPanel panel = new JPanel();
        panel.setBackground(Color.red);//color de fondo

        JLabel etiqueta = new JLabel("Bienvenido ");
        JButton boton = new JButton("Aceptar");
        JButton botonLambda = new JButton("saludos");

        //añadir componentes al panel
        panel.add(etiqueta);
        panel.add(boton);
        panel.add(botonLambda);

        //meter el panel dentro del JFrame
        ventana.add(panel);

        //forma clasica de añadir una accion
        boton.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                JOptionPane.showMessageDialog(ventana, "Presionaste el botón");
            }
        });

        //crear una accion con lambda
        botonLambda.addActionListener( e -> JOptionPane.showMessageDialog(ventana, "Hola"));
        ventana.setVisible(true);

    }
}
