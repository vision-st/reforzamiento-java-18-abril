# Reforzamiento Java — DUOC 2026

Proyecto educativo de reforzamiento de fundamentos Java desarrollado en DUOC. Contiene tres módulos progresivos: métodos básicos, interfaces gráficas con Swing y un proyecto integrador de agenda de contactos.

---

## Tabla de Contenidos

- [Requisitos](#requisitos)
- [Estructura del Proyecto](#estructura-del-proyecto)
- [Módulo 1 — Métodos](#módulo-1--métodos)
- [Módulo 2 — Interfaces Gráficas con Swing](#módulo-2--interfaces-gráficas-con-swing)
- [Módulo 3 — Proyecto Integrador: Agenda de Contactos](#módulo-3--proyecto-integrador-agenda-de-contactos)
- [Cómo Ejecutar](#cómo-ejecutar)
- [Conceptos Clave Cubiertos](#conceptos-clave-cubiertos)

---

## Requisitos

| Herramienta | Versión mínima |
|---|---|
| Java JDK | 24 |
| Apache Maven | 3.8+ |
| IDE recomendado | IntelliJ IDEA |

---

## Estructura del Proyecto

```
EjemplosReforzamiento/
├── pom.xml                             # Configuración Maven
├── contactos.txt                       # Archivo de datos de la agenda
└── src/
    └── main/
        └── java/
            └── com/duoc/
                ├── Main.java                          # Punto de entrada principal
                ├── metodos/
                │   └── CalcularSuma.java              # Módulo 1: métodos básicos
                ├── grafica/
                │   └── EjecucionVentanas.java         # Módulo 2: ventanas Swing
                └── proyectointegrador/
                    ├── Main.java                      # Punto de entrada de la agenda
                    ├── Contacto.java                  # Modelo de datos
                    └── AgendaSwing.java               # Aplicación GUI completa
```

---

## Módulo 1 — Métodos

**Archivo:** `src/main/java/com/duoc/metodos/CalcularSuma.java`

Demuestra la declaración y uso de métodos en Java, incluyendo modificadores de acceso, métodos estáticos e instancia, y retorno de valores.

### Métodos implementados

| Método | Tipo | Descripción |
|---|---|---|
| `animo()` | `static void` | Imprime mensaje motivacional en consola |
| `sumar(int, int)` | `void` | Suma dos enteros e imprime el resultado |
| `restar(int, int)` | `void` | Resta dos enteros e imprime el resultado |
| `multiplicarSecreto(int, int)` | `private int` | Multiplicación interna; accesible solo dentro de la clase |
| `multiplicar(int, int)` | `public int` | Expone la multiplicación delegando a `multiplicarSecreto` |

### Conceptos demostrados

- **Método estático (`static`):** `animo()` se puede llamar directamente con el nombre de la clase sin instanciar — `CalcularSuma.animo()`.
- **Método de instancia:** `sumar`, `restar` y `multiplicar` requieren crear un objeto `CalcularSuma` antes de usarlos.
- **Encapsulamiento (`private`):** `multiplicarSecreto` no es accesible desde fuera de la clase; representa lógica interna.
- **Retorno de valor (`return`):** `multiplicar` devuelve un `int` que puede guardarse en una variable o usarse directamente en una expresión.

### Ejemplo de uso (en `com.duoc.Main`)

```java
CalcularSuma.animo();                         // método estático — sin instancia
CalcularSuma calcular = new CalcularSuma();   // instancia necesaria para los demás
calcular.sumar(2, 3);                         // imprime: SUMA: 5
calcular.restar(3, 1);                        // imprime: RESTA: 2
int resultado = calcular.multiplicar(5, 6);   // retorna 36
System.out.println("Multi: " + resultado);   // imprime: Multi: 36
```

---

## Módulo 2 — Interfaces Gráficas con Swing

**Archivo:** `src/main/java/com/duoc/grafica/EjecucionVentanas.java`

Contiene cinco métodos que muestran el uso progresivo de Java Swing, desde una ventana vacía hasta manejo de eventos con lambdas.

### Métodos / ventanas disponibles

#### `ejecutarVentanaSimple()`
La ventana más básica posible: un `JFrame` de 400×300 sin componentes internos. Enseña la configuración mínima para mostrar una ventana.

```java
JFrame ventana = new JFrame("La primera ventana");
ventana.setSize(400, 300);
ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
ventana.setLocationRelativeTo(null);  // centra la ventana en pantalla
ventana.setVisible(true);
```

#### `ejecutarVentanaConPanel()`
Agrega un `JPanel` con fondo naranja que contiene una etiqueta (`JLabel`) y un botón (`JButton`). El botón aún no tiene evento asociado.

Componentes:
- `JPanel` — contenedor para agrupar elementos
- `JLabel` — texto no interactivo
- `JButton` — botón sin acción aún

#### `ejecutarVentanaConPanelyEvento()`
Introduce el manejo de eventos usando dos enfoques para el mismo concepto:

**Clase anónima (estilo clásico):**
```java
boton.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        JOptionPane.showMessageDialog(ventana, "Me apretaste !!");
    }
});
```

**Lambda (estilo moderno):**
```java
botonLambda.addActionListener(e -> JOptionPane.showMessageDialog(ventana, "wena"));
```

Ambas formas son equivalentes. La lambda es más concisa cuando la lógica cabe en una línea.

#### `ejecutarVentanaConPanelIgnacio()`
Ventana de 600×400 con panel verde. Refuerza el patrón de clase anónima con dos botones, cada uno con su propio mensaje.

#### `ejecutarVentanaConPanelMax()`
Ventana de 350×300 con panel rojo. Resume todos los conceptos anteriores: panel con fondo, label, botón clásico y botón lambda, todo en una sola ventana compacta. **Esta es la ventana que está activa en `com.duoc.Main`.**

### Flujo de construcción de una ventana Swing

```
JFrame (ventana principal)
  └── JPanel (área de contenido con fondo de color)
        ├── JLabel  (texto)
        └── JButton (botón con evento)
```

---

## Módulo 3 — Proyecto Integrador: Agenda de Contactos

Aplicación de escritorio completa para gestionar contactos. Combina todos los conceptos anteriores: POO, colecciones, archivos, layouts y eventos.

### Archivos

| Archivo | Responsabilidad |
|---|---|
| `Contacto.java` | Modelo de datos (nombre, teléfono, email) |
| `AgendaSwing.java` | Vista y controlador (GUI + lógica) |
| `Main.java` | Punto de entrada |

---

### `Contacto.java` — Modelo de Datos

Clase POJO que representa un contacto con tres atributos privados.

```java
public class Contacto {
    private String nombre, telefono, email;

    public Contacto(String nombre, String telefono, String email) { ... }

    // Getters
    public String getNombre()   { return nombre; }
    public String getTelefono() { return telefono; }
    public String getEmail()    { return email; }

    @Override
    public String toString() {
        return nombre + " | " + telefono + " | " + email;
    }

    public String aLineaCSV() {
        return nombre + " | " + telefono + " | " + email;
    }
}
```

- `toString()` controla cómo se muestra el objeto en el `JTextArea`.
- `aLineaCSV()` genera la línea que se escribe en `contactos.txt`.

---

### `AgendaSwing.java` — GUI Principal

Extiende `JFrame` directamente, lo que permite configurar la ventana desde el constructor de la misma clase.

#### Layout

```
┌──────────────────────────────────────────┐
│  [NORTH]  Formulario (GridLayout 3×2)    │
│           Nombre:   [ campo de texto ]   │
│           Teléfono: [ campo de texto ]   │
│           Email:    [ campo de texto ]   │
├──────────────────────────────────────────┤
│  [CENTER] Lista de Contactos (JTextArea) │
│           con JScrollPane                │
├──────────────────────────────────────────┤
│  [SOUTH]  [Agregar][Mostrar][Guardar]    │
│           [Cargar][Limpiar][Salir]       │
└──────────────────────────────────────────┘
```

#### Componentes de la GUI

| Componente | Tipo | Función |
|---|---|---|
| `txtNombre` | `JTextField` | Entrada del nombre |
| `txtTelefono` | `JTextField` | Entrada del teléfono |
| `txtEmail` | `JTextField` | Entrada del email |
| `areaLista` | `JTextArea` | Muestra la lista de contactos (solo lectura) |
| `btnAgregar` | `JButton` | Valida y agrega el contacto a la lista en memoria |
| `btnMostrar` | `JButton` | Refresca el `JTextArea` con la lista actual |
| `btnGuardar` | `JButton` | Escribe todos los contactos en `contactos.txt` |
| `btnCargar` | `JButton` | Lee `contactos.txt` y carga los contactos en memoria |
| `btnLimpiar` | `JButton` | Vacía los tres campos del formulario |
| `btnSalir` | `JButton` | Abre el diálogo de confirmación de cierre |

#### Manejo de Eventos — dos estilos

El botón `Agregar` usa **clase anónima** para mostrar el estilo tradicional:

```java
btnAgregar.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        agregarContacto();
    }
});
```

Los demás botones usan **lambda**, más conciso:

```java
btnMostrar.addActionListener(e -> mostrarContactos());
btnGuardar.addActionListener(e -> guardarEnArchivo());
btnCargar .addActionListener(e -> cargarDesdeArchivo());
btnLimpiar.addActionListener(e -> limpiarFormulario());
btnSalir  .addActionListener(e ->
    dispatchEvent(new WindowEvent(this, WindowEvent.WINDOW_CLOSING)));
```

#### Validaciones al agregar contacto

1. Ningún campo puede estar vacío.
2. Ningún campo puede contener el carácter `;` (reservado como separador de parsing).

#### Persistencia en archivo

**Guardar** (`guardarEnArchivo`):  
Usa `BufferedWriter` + `FileWriter` para escribir cada contacto como una línea en `contactos.txt` usando el formato de `aLineaCSV()`:
```
nombre | telefono | email
```

**Cargar** (`cargarDesdeArchivo`):  
Usa `BufferedReader` + `FileReader`. Cada línea se parte con `split(";")` para reconstruir objetos `Contacto`. Si el archivo no existe, muestra un aviso.

#### Cierre con confirmación

Se implementa mediante `WindowAdapter`, sobrescribiendo `windowClosing`:

```java
addWindowListener(new WindowAdapter() {
    @Override
    public void windowClosing(WindowEvent e) {
        int op = JOptionPane.showConfirmDialog(AgendaSwing.this,
            "¿Desea guardar los contactos antes de salir?",
            "Confirmar salida", JOptionPane.YES_NO_CANCEL_OPTION);
        if (op == JOptionPane.YES_OPTION)  { guardarEnArchivo(); System.exit(0); }
        else if (op == JOptionPane.NO_OPTION) { System.exit(0); }
        // CANCEL: no hace nada, la app continúa
    }
});
```

La ventana usa `DO_NOTHING_ON_CLOSE` para que el sistema no la cierre automáticamente y el control pase al `WindowListener`.

---

## Cómo Ejecutar

### Opción A — Desde IntelliJ IDEA

1. Abrir el proyecto (File → Open → seleccionar la carpeta raíz).
2. Esperar que Maven descargue dependencias.
3. Para el **Módulo 1 y 2**: ejecutar `com.duoc.Main`.
4. Para el **Proyecto Integrador**: ejecutar `com.duoc.proyectointegrador.Main`.

### Opción B — Línea de comandos con Maven

```bash
# Compilar
mvn compile

# Ejecutar la agenda de contactos
mvn exec:java -Dexec.mainClass="com.duoc.proyectointegrador.Main"

# Ejecutar los ejemplos de ventanas
mvn exec:java -Dexec.mainClass="com.duoc.Main"
```

---

## Conceptos Clave Cubiertos

| Concepto | Dónde se aplica |
|---|---|
| Métodos estáticos vs. instancia | `CalcularSuma` |
| Modificadores de acceso (`public`, `private`) | `CalcularSuma.multiplicarSecreto` |
| Retorno de valores | `CalcularSuma.multiplicar` |
| `JFrame`, `JPanel`, `JLabel`, `JButton` | `EjecucionVentanas` |
| Manejo de eventos — clase anónima | `EjecucionVentanas`, `AgendaSwing.btnAgregar` |
| Manejo de eventos — lambda | `EjecucionVentanas`, `AgendaSwing` (resto de botones) |
| Encapsulamiento (getters, atributos privados) | `Contacto` |
| Colecciones (`ArrayList`) | `AgendaSwing.contactos` |
| Layout Managers (`BorderLayout`, `GridLayout`, `FlowLayout`) | `AgendaSwing` |
| Lectura/escritura de archivos (`BufferedReader/Writer`) | `AgendaSwing.guardarEnArchivo`, `cargarDesdeArchivo` |
| `WindowListener` y control de cierre | `AgendaSwing` constructor |
| POO — herencia de `JFrame` | `AgendaSwing extends JFrame` |

---

*Proyecto educativo — DUOC 2026 — Fundamentos de Programación Java*
