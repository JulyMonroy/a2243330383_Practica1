package libreria;

import java.io.*;
import java.util.ArrayList;

/**
 * Clase Utilidad: Archivotxt
 * Guarda y carga datos en archivos de texto separados por comas (CSV).
 * Usada por las vistas/controladores para persistencia de datos.
 */
public class Archivotxt {

    private String nombreArchivo;

    public Archivotxt(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Guarda un String de texto en el archivo (sobreescribe)
    public void guardar(String texto) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(nombreArchivo))) {
            writer.write(texto);
        } catch (IOException e) {
            System.err.println("Error al guardar el archivo: " + e.getMessage());
        }
    }

    // Carga el archivo y retorna cada campo separado por coma como String en la lista
    public ArrayList<String> cargar() {
        ArrayList<String> lineas = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(nombreArchivo))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                String[] elementos = linea.split(",");
                for (String elemento : elementos) {
                    lineas.add(elemento.trim());
                }
            }
        } catch (IOException e) {
            System.err.println("Error al cargar el archivo: " + e.getMessage());
        }
        return lineas;
    }

    // Carga el archivo y retorna cada linea como arreglo de campos (split por coma)
    // Util para reconstruir objetos directamente
    public ArrayList<String[]> cargarLineas() {
        ArrayList<String[]> lineas = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(nombreArchivo))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                if (!linea.trim().isEmpty()) {
                    String[] campos = linea.split(",");
                    // Limpiar espacios en cada campo
                    for (int i = 0; i < campos.length; i++) {
                        campos[i] = campos[i].trim();
                    }
                    lineas.add(campos);
                }
            }
        } catch (IOException e) {
            System.err.println("Error al cargar el archivo: " + e.getMessage());
        }
        return lineas;
    }
}