package modelo;

import java.util.ArrayList;
import javax.swing.JComboBox;

/**
 * Clase Modelo: ListaCategorias
 * Gestiona una coleccion de objetos Categoria.
 * Evita IDs duplicados al agregar.
 */
public class ListaCategorias {

    private ArrayList<Categoria> categorias;

    public ListaCategorias() {
        this.categorias = new ArrayList<>();
    }

    // Agrega una categoria solo si el ID no existe ya
    public void agregarCategoria(Categoria categoria) {
        if (buscarCategoriaPorId(categoria.getIdcategoria()) == null) {
            categorias.add(categoria);
        }
    }

    // Elimina una categoria por su ID
    public void eliminarCategoriaPorId(String id) {
        Categoria categoria = buscarCategoriaPorId(id);
        if (categoria != null) {
            categorias.remove(categoria);
        }
    }

    // Retorna todas las categorias como texto (para JTextArea)
    public String toLineas() {
        String resultado = "";
        for (Categoria categoria : categorias) {
            resultado += categoria.toString() + "\n";
        }
        return resultado;
    }

    // Busca y retorna el nombre de una categoria por su ID
    public String buscarCategoria(String id) {
        Categoria categoria = buscarCategoriaPorId(id);
        return (categoria != null) ? categoria.getCategoria() : null;
    }

    // Carga las categorias dentro de un JComboBox y lo retorna
    public JComboBox<Categoria> agregarCategoriasAComboBox(JComboBox<Categoria> comboBox) {
        JComboBox<Categoria> aux = comboBox;
        aux.removeAllItems();
        for (Categoria categoria : categorias) {
            aux.addItem(categoria);
        }
        return aux;
    }

    // Retorna las categorias como arreglo de Object (para JComboBox inicial)
    public Object[] CategoriasArreglo() {
        return this.categorias.toArray();
    }

    // Metodo privado: busca un objeto Categoria por su ID
    private Categoria buscarCategoriaPorId(String id) {
        for (Categoria categoria : categorias) {
            if (categoria.getIdcategoria().equals(id)) {
                return categoria;
            }
        }
        return null;
    }

    // Carga categorias desde un ArrayList de String[] leido del archivo CSV
    public void cargarCategorias(ArrayList<String[]> categoriasString) {
        for (String[] catString : categoriasString) {
            String idCategoria    = catString[0];
            String nombreCategoria = catString[1];
            Categoria categoria = new Categoria(idCategoria, nombreCategoria);
            this.agregarCategoria(categoria);
        }
    }
}