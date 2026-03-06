package vista;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import modelo.Categoria;
import modelo.Insumo;
import modelo.ListaCategorias;
import modelo.ListaInsumos;

/**
 * Vista + Controlador: Practica03_a
 *
 * Formulario CRUD completo para administrar Insumos.
 * Usa las clases del paquete modelo: Insumo, ListaInsumos, Categoria, ListaCategorias.
 *
 * FLUJO DE BOTONES:
 *   Agregar → activa campos para captura → Salvar guarda el insumo
 *   Eliminar → muestra dialogo para elegir ID a eliminar
 *   Salir / Cancelar → cierra o cancela la operacion actual
 */
public class Practica03_a extends JFrame implements ActionListener {

    // ── Modelo ────────────────────────────────────────────────────────────
    private ListaInsumos     listainsumo;
    private ListaCategorias  listacategorias;

    // ── Componentes de la Vista (variables globales) ──────────────────────
    private JComboBox<Categoria> ComboCategoria;
    private JTextField           Tid;
    private JTextField           Tinsumo;
    private JButton              Bagregar;
    private JButton              Beliminar;
    private JButton              Bsalir;
    private JTextArea            areaProductos;
    private JPanel               panelFormulario;

    public static void main(String[] args) {
        new Practica03_a();
    }

    public Practica03_a() {
        super("Administracion de Productos");

        // Inicializar listas del modelo
        this.inicializarcategorias();
        this.listainsumo = new ListaInsumos();

        // Configurar ventana
        setBounds(0, 0, 390, 370);
        panelFormulario = new JPanel();
        panelFormulario.setLayout(null);
        getContentPane().add(panelFormulario, java.awt.BorderLayout.CENTER);

        // ── Categoria (ComboBox) ──────────────────────────────────────────
        JLabel labelCategoria = new JLabel("Categoria:");
        labelCategoria.setBounds(10, 66, 71, 20);
        //ComboCategoria = new JComboBox<>(this.listacategorias.CategoriasArreglo());
        ComboCategoria.setEditable(false);
        ComboCategoria.setBounds(91, 66, 160, 20);
        ComboCategoria.addActionListener(this);
        panelFormulario.add(labelCategoria);
        panelFormulario.add(ComboCategoria);

        // ── ID ────────────────────────────────────────────────────────────
        JLabel labelId = new JLabel("ID:");
        labelId.setBounds(10, 9, 71, 20);
        this.Tid = new JTextField(10);
        this.Tid.setEditable(false);
        this.Tid.setBounds(91, 9, 147, 20);
        panelFormulario.add(labelId);
        panelFormulario.add(this.Tid);

        // ── Insumo ────────────────────────────────────────────────────────
        JLabel labelInsumo = new JLabel("Insumo:");
        labelInsumo.setBounds(10, 34, 71, 20);
        this.Tinsumo = new JTextField(20);
        this.Tinsumo.setEditable(false);
        this.Tinsumo.setBounds(91, 35, 147, 20);
        panelFormulario.add(labelInsumo);
        panelFormulario.add(this.Tinsumo);

        // ── Boton Agregar ─────────────────────────────────────────────────
        this.Bagregar = new JButton("Agregar");
        this.Bagregar.setBounds(20, 104, 111, 20);
        this.Bagregar.addActionListener(this);
        panelFormulario.setLayout(null);
        panelFormulario.add(this.Bagregar);

        // ── Boton Eliminar ────────────────────────────────────────────────
        this.Beliminar = new JButton("Eliminar");
        this.Beliminar.setBounds(153, 104, 111, 20);
        this.Beliminar.addActionListener(this);
        panelFormulario.add(this.Beliminar);
        panelFormulario.setLayout(null);

        // ── Boton Salir ───────────────────────────────────────────────────
        this.Bsalir = new JButton("Salir");
        this.Bsalir.setBounds(274, 104, 79, 20);
        this.Bsalir.addActionListener(this);
        panelFormulario.add(this.Bsalir);

        // ── Area de texto (con scroll) ────────────────────────────────────
        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(10, 132, 357, 179);
        panelFormulario.add(scrollPane);
        this.areaProductos = new JTextArea(10, 40);
        scrollPane.setViewportView(this.areaProductos);
        this.areaProductos.setEditable(false);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    // ── METODOS DEL MODELO ────────────────────────────────────────────────

    /** Inicializa 4 categorias predeterminadas */
    public void inicializarcategorias() {
        this.listacategorias = new ListaCategorias();
        Categoria nodo1 = new Categoria("01", "Materiales");
        Categoria nodo2 = new Categoria("02", "Mano de Obra");
        Categoria nodo3 = new Categoria("03", "Maquinaria y Equipo");
        Categoria nodo4 = new Categoria("04", "Servicios");
        this.listacategorias.agregarCategoria(nodo1);
        this.listacategorias.agregarCategoria(nodo2);
        this.listacategorias.agregarCategoria(nodo3);
        this.listacategorias.agregarCategoria(nodo4);
    }

    // ── METODOS DEL CONTROLADOR ───────────────────────────────────────────

    /** Regresa la interfaz al estado inicial */
    public void VolveralInicio() {
        this.Bagregar.setText("Agregar");
        this.Bsalir.setText("Salir");
        this.Beliminar.setEnabled(true);
        this.Tid.setEditable(false);
        this.Tinsumo.setEditable(false);
        this.ComboCategoria.setEditable(false);
        this.Tid.setText("");
        this.Tinsumo.setText("");
        this.ComboCategoria.setSelectedIndex(0);
    }

    /** Verifica que los campos no esten vacios */
    private boolean esDatosCompletos() {
        return !this.Tid.getText().trim().isEmpty()
            && !this.Tinsumo.getText().trim().isEmpty();
    }

    /**
     * Altas: alterna entre el modo "Agregar" y el modo "Salvar".
     * En modo Agregar: habilita los campos de captura.
     * En modo Salvar: valida y guarda el nuevo insumo en el modelo.
     */
    public void Altas() {
        if (this.Bagregar.getText().compareTo("Agregar") == 0) {
            // Cambiar a modo de captura
            this.Bagregar.setText("Salvar");
            this.Bsalir.setText("Cancelar");
            this.Beliminar.setEnabled(false);
            this.Tid.setEditable(true);
            this.Tinsumo.setEditable(true);
            this.ComboCategoria.setEditable(true);
            this.ComboCategoria.setFocusable(true);
        } else {
            // Intentar guardar
            if (esDatosCompletos()) {
                String id          = this.Tid.getText().trim();
                String insumo      = this.Tinsumo.getText().trim();
                String idcategoria = ((Categoria) this.ComboCategoria.getSelectedItem())
                                        .getIdcategoria().trim();
                Insumo nodo = new Insumo(id, insumo, idcategoria);
                if (!this.listainsumo.agregarInsumo(nodo)) {
                    JOptionPane.showMessageDialog(this,
                        "Lo siente el id " + id + " ya existe, lo tiene asignado: "
                        + this.listainsumo.buscarInsumo(id));
                } else {
                    this.areaProductos.setText(this.listainsumo.toString());
                }
            }
            this.VolveralInicio();
        }
    }

    /**
     * Eliminar: muestra un dialogo de seleccion con los IDs disponibles
     * y elimina el insumo elegido del modelo.
     */
    public void Eliminar() {
        Object[] opciones = this.listainsumo.idinsumos();
        String id = (String) JOptionPane.showInputDialog(
            null,
            "Seleccione una opcion:",
            "Eliminacion de Insumos",
            JOptionPane.PLAIN_MESSAGE,
            null,
            opciones,
            opciones.length > 0 ? opciones[0] : null
        );
        if ((id != null) && (!id.isEmpty())) {
            if (!this.listainsumo.eliminarInsumoPorId(id)) {
                JOptionPane.showMessageDialog(this, "No existe ese id");
            } else {
                this.areaProductos.setText(this.listainsumo.toString());
            }
        }
    }

    /** Enruta los eventos de los botones al metodo correspondiente */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == this.Bagregar) {
            this.Altas();
        } else if (e.getSource() == this.Beliminar) {
            this.Eliminar();
        } else if (e.getSource() == this.Bsalir) {
            if (this.Bsalir.getText().compareTo("Cancelar") == 0) {
                this.VolveralInicio();
            } else {
                this.dispose();
            }
        }
    }
}