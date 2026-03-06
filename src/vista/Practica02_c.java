package vista;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.text.NumberFormatter;
import java.text.NumberFormat;

/**
 * Vista + Controlador: Practica02_c
 *
 * Muestra todos los componentes de entrada de datos mas comunes:
 *   - JButton           → boton de accion
 *   - JTextField        → campo de texto de una linea
 *   - JPasswordField    → campo de contrasena (oculta caracteres)
 *   - JTextArea         → area de texto multi-linea (dentro de JScrollPane)
 *   - JFormattedTextField → campo con formato numerico
 *   - JSpinner          → selector numerico con flechas
 *   - JSlider           → selector numerico con deslizador
 *   - JComboBox         → lista desplegable de opciones
 *
 * Al presionar el boton, muestra los valores de todos los campos en un dialogo.
 */
public class Practica02_c extends JFrame implements ActionListener {

    // ── Variables globales (necesarias para actionPerformed) ──────────────
    private JComboBox<String>      comboBox;
    private JPanel                 panel;
    private JButton                Bsalir;
    private JTextField             campoTexto;
    private JPasswordField         campoPassword;
    private JTextArea              areaTexto;
    private JFormattedTextField    campoFormateado;
    private JSpinner               spinner;
    private JSlider                slider;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                Practica02_c ventana = new Practica02_c();
            }
        });
    }

    public Practica02_c() {
        setTitle("Ejemplo de componentes de entrada de texto");
        setSize(442, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Panel principal con layout nulo
        panel = new JPanel();
        panel.setBounds(0, 0, 403, 365);
        panel.setLayout(null);

        // ── JButton ──────────────────────────────────────────────────────
        JLabel etiqueta1 = new JLabel("JButton:");
        etiqueta1.setBounds(0, 3, 178, 36);
        Bsalir = new JButton("Haz clic para Salir");
        Bsalir.setBounds(188, 3, 172, 36);
        Bsalir.addActionListener(this);
        panel.setLayout(null);
        panel.add(etiqueta1);
        panel.add(Bsalir);

        // ── JTextField ───────────────────────────────────────────────────
        JLabel etiqueta2 = new JLabel("JTextField:");
        etiqueta2.setBounds(0, 49, 148, 36);
        campoTexto = new JTextField();
        campoTexto.setBounds(188, 50, 172, 36);
        panel.add(etiqueta2);
        panel.add(campoTexto);

        // ── JPasswordField ───────────────────────────────────────────────
        JLabel etiqueta3 = new JLabel("JPasswordField:");
        etiqueta3.setBounds(0, 95, 148, 36);
        campoPassword = new JPasswordField();
        campoPassword.setBounds(188, 97, 172, 36);
        panel.add(etiqueta3);
        panel.add(campoPassword);

        // ── JTextArea (dentro de JScrollPane) ────────────────────────────
        JLabel etiqueta4 = new JLabel("JTextArea:");
        etiqueta4.setBounds(0, 141, 148, 36);
        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(188, 141, 172, 36);
        areaTexto = new JTextArea();
        scrollPane.setViewportView(areaTexto);
        panel.add(etiqueta4);
        panel.add(scrollPane);

        // ── JFormattedTextField ───────────────────────────────────────────
        JLabel etiqueta5 = new JLabel("JFormattedTextField:");
        etiqueta5.setBounds(0, 187, 141, 36);
        campoFormateado = new JFormattedTextField();
        campoFormateado.setBounds(188, 187, 172, 36);
        campoFormateado.setValue(12345.67);
        panel.add(etiqueta5);
        panel.add(campoFormateado);

        // ── JSpinner ──────────────────────────────────────────────────────
        JLabel etiqueta6 = new JLabel("JSpinner:");
        etiqueta6.setBounds(0, 233, 141, 36);
        SpinnerNumberModel modeloSpinner = new SpinnerNumberModel(0, 0, 100, 1);
        getContentPane().setLayout(null);
        spinner = new JSpinner(modeloSpinner);
        spinner.setBounds(188, 233, 172, 36);
        panel.add(etiqueta6);
        panel.add(spinner);

        // ── JSlider ───────────────────────────────────────────────────────
        JLabel etiqueta7 = new JLabel("JSlider:");
        etiqueta7.setBounds(0, 279, 148, 36);
        slider = new JSlider(JSlider.HORIZONTAL, 0, 100, 50);
        slider.setBounds(188, 280, 178, 36);
        slider.setMajorTickSpacing(20);
        slider.setMinorTickSpacing(5);
        slider.setPaintTicks(true);
        slider.setPaintLabels(true);
        panel.add(etiqueta7);
        panel.add(slider);

        // ── JComboBox ─────────────────────────────────────────────────────
        JLabel etiqueta8 = new JLabel("JComboBox:");
        etiqueta8.setBounds(0, 325, 148, 36);
        String[] opciones = {"Opcion 1", "Opcion 2", "Opcion 3"};
        comboBox = new JComboBox<>(opciones);
        comboBox.setBounds(188, 325, 172, 36);
        panel.add(etiqueta8);
        panel.add(comboBox);

        getContentPane().add(panel);
        setVisible(true);
    }

    // ── CONTROLADOR ───────────────────────────────────────────────────────
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == this.Bsalir) {
            String cadena = " valor de Jtextfield "   + this.campoTexto.getText().trim();
            cadena = cadena + "\n" + " valor de Jtextfield " + this.campoPassword.getText().trim();
            cadena = cadena + "\n" + " valor de Jtextarea "  + this.areaTexto.getText();
            cadena = cadena + "\n" + " valor de Jformattedtextfiel " + this.campoFormateado.getText().trim();
            cadena = cadena + "\n" + " valor de spinner "    + String.valueOf(this.spinner.getValue());
            cadena = cadena + "\n" + " valor de slider "     + String.valueOf(this.slider.getValue());

            // Solo agrega el combo si hay un elemento seleccionado
            if (comboBox.getSelectedIndex() > -1) {
                cadena = cadena + "\n" + " valor de combo es " + this.comboBox.getSelectedItem().toString();
            }

            JOptionPane.showMessageDialog(this, cadena);
        }
    }
}