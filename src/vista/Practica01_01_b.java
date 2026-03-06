package vista;

import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

/**
 * Vista: Practica01_01_b
 * Demuestra los contenedores secundarios mas comunes de Java Swing:
 *   - Pestana 1: JPanel (contenedor basico)
 *   - Pestana 2: JScrollPane (con barras de desplazamiento)
 *   - Pestana 3: JDesktopPane (area de escritorio virtual)
 *   - Pestana 4: JInternalFrame (ventana interna dentro del escritorio)
 */
public class Practica01_01_b extends JFrame {

    private JTabbedPane contentPane;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Practica01_01_b frame = new Practica01_01_b();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public Practica01_01_b() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Frame Practica01_01_b");
        setBounds(100, 100, 450, 300);

        // JTabbedPane como contenido principal
        contentPane = new JTabbedPane();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

        // Pestana 1: JPanel vacio
        contentPane.addTab("Pestana 1", new JPanel());

        // Pestana 2: JScrollPane con barras siempre visibles
        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_ALWAYS);
        scrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        contentPane.addTab("Pestana 2", scrollPane);

        // Pestana 3: JDesktopPane (area de trabajo virtual)
        JDesktopPane desktopPane = new JDesktopPane();
        contentPane.addTab("Pestana 3", null, desktopPane, null);

        // Pestana 4: JInternalFrame dentro del JDesktopPane
        JInternalFrame internalFrame = new JInternalFrame("New JInternalFrame");
        contentPane.addTab("Pestana 4", null, internalFrame, null);
        internalFrame.setVisible(true);

        setContentPane(contentPane);
    }
}