package modelo;

import java.util.ArrayList;

/**
 * Clase Modelo: ListaInsumos
 * Gestiona una coleccion de objetos Insumo.
 * Evita IDs duplicados. Permite agregar, eliminar y buscar insumos.
 */
public class ListaInsumos {

    private ArrayList<Insumo> insumos;

    public ListaInsumos() {
        this.insumos = new ArrayList<>();
    }

    // Agrega un insumo solo si el ID no existe. Retorna true si se agrego.
    public boolean agregarInsumo(Insumo insumo) {
        if (buscarInsumoPorId(insumo.getIdProducto()) == null) {
            insumos.add(insumo);
            return true;
        }
        return false;
    }

    // Elimina un insumo por su ID. Retorna true si se elimino.
    public boolean eliminarInsumoPorId(String id) {
        Insumo insumo = buscarInsumoPorId(id);
        if (insumo != null) {
            insumos.remove(insumo);
            return true;
        }
        return false;
    }

    // Busca y retorna el nombre de un insumo por su ID
    public String buscarInsumo(String id) {
        Insumo insumo = buscarInsumoPorId(id);
        return (insumo != null) ? insumo.getProducto() : null;
    }

    // Retorna los IDs de todos los insumos (para JOptionPane de eliminacion)
    public String[] idinsumos() {
        String[] datos = new String[this.insumos.size()];
        int pos = 0;
        for (Insumo nodo : this.insumos) {
            datos[pos] = nodo.getIdProducto();
            pos++;
        }
        return datos;
    }

    // Retorna todos los insumos formateados como texto (para JTextArea)
    @Override
    public String toString() {
        String resultado = "";
        for (Insumo insumo : insumos) {
            resultado += insumo.toString() + "\n";
        }
        return resultado;
    }

    // Metodo privado: busca un objeto Insumo por su ID
    private Insumo buscarInsumoPorId(String id) {
        for (Insumo insumo : insumos) {
            if (insumo.getIdProducto().equals(id)) {
                return insumo;
            }
        }
        return null;
    }

    // Carga insumos desde un ArrayList de String[] leido del archivo CSV
    public void cargarInsumos(ArrayList<String[]> insumosString) {
        for (String[] insumoString : insumosString) {
            String id         = insumoString[0];
            String insumo     = insumoString[1];
            String idCategoria = insumoString[2];
            Insumo nodo = new Insumo(id, insumo, idCategoria);
            this.agregarInsumo(nodo);
        }
    }
}