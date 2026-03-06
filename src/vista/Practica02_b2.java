package vista;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

/**
 * Vista + Controlador: Practica02_b2
 *
 * Extiende Practica02_b agregando un MNEMONICO DE TECLADO.
 * Presionar Alt+S tiene el mismo efecto que hacer clic en "Salir".
 *
 * setMnemonic(KeyEvent.VK_S)      → asigna Alt+S como atajo
 * setDisplayedMnemonicIndex(0)    → subraya la primera letra "S" en el boton
 */
public class Practica02_b2 extends JFrame implements ActionListener {

    private JPanel PanelPrincipal;
    private JButton Bsalir;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Practica02_b2 frame = new Practica02_b2();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public Practica02_b2() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Frame Practica02_b2");
        setBounds(100, 100, 348, 233);

        PanelPrincipal = new JPanel();
        PanelPrincipal.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(PanelPrincipal);
        PanelPrincipal.setLayout(null);

        Bsalir = new JButton("Salir");
        Bsalir.setBounds(104, 87, 89, 23);
        Bsalir.setMnemonic(KeyEvent.VK_S);          // Alt+S activa el boton
        Bsalir.setDisplayedMnemonicIndex(0);         // Subraya la "S" del texto
        Bsalir.addActionListener(this);
        PanelPrincipal.add(Bsalir);
    }

    // ── CONTROLADOR ───────────────────────────────────────────────────────
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == this.Bsalir) {
            JOptionPane.showMessageDialog(this, "Hasta Luego");
            this.dispose();
        }
    }
}