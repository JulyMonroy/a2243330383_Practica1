package vista;

import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

/**
 * Vista: Practica02_a
 * Agrega un JButton "Salir" usando layout nulo (posicionamiento manual).
 * NOTA: El boton todavia no realiza ninguna accion.
 *
 * ADVERTENCIA: setLayout(null) coloca componentes con setBounds().
 * Puede causar problemas en diferentes resoluciones. Se corrige
 * en practicas posteriores usando LayoutManagers.
 */
public class Practica02_a extends JFrame {

    private JPanel PanelPrincipal;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Practica02_a frame = new Practica02_a();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public Practica02_a() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Frame Practica02_a");
        setBounds(100, 100, 450, 300);

        PanelPrincipal = new JPanel();
        PanelPrincipal.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(PanelPrincipal);

        // Layout nulo: posicionamos componentes manualmente con setBounds
        PanelPrincipal.setLayout(null);

        // Crear boton y posicionarlo en coordenadas (x=145, y=124, w=89, h=23)
        JButton Bsalir = new JButton("Salir");
        Bsalir.setBounds(145, 124, 89, 23);
        PanelPrincipal.add(Bsalir);
    }
}