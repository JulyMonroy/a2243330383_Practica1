package vista;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

/**
 * Vista + Controlador: Practica02_b
 *
 * Implementa ActionListener directamente en la clase (patron comun en Swing).
 * Al hacer clic en "Salir":
 *   1. Muestra un dialogo con mensaje "Hasta Luego"
 *   2. Cierra la ventana con dispose()
 *
 * IMPORTANTE: Bsalir debe ser variable de instancia (global)
 * para que actionPerformed() pueda acceder a ella con getSource().
 */
public class Practica02_b extends JFrame implements ActionListener {

    private JPanel PanelPrincipal;
    private JButton Bsalir;       // ★ Variable global: necesaria para getSource()

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Practica02_b frame = new Practica02_b();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public Practica02_b() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Frame Practica02_b");
        setBounds(100, 100, 450, 300);

        PanelPrincipal = new JPanel();
        PanelPrincipal.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(PanelPrincipal);
        PanelPrincipal.setLayout(null);

        Bsalir = new JButton("Salir");
        Bsalir.setBounds(145, 124, 89, 23);
        Bsalir.addActionListener(this);  // Registrar THIS como el listener
        PanelPrincipal.add(Bsalir);
    }

    // ── CONTROLADOR: responde a eventos de los componentes ────────────────
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == this.Bsalir) {
            JOptionPane.showMessageDialog(this, "Hasta Luego");
            this.dispose();
        }
    }
}