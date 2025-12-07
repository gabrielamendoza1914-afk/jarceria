/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jarceria;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class productosCSV {


    private static final String FILE_NAME = "productos.csv"; // ruta relativa al proyecto

    // Guardar: uso TAB como separador para evitar problemas con comas en descripciones.
    public static boolean guardarProducto(Producto p) {
        try (FileWriter writer = new FileWriter(FILE_NAME, true);
             BufferedWriter bw = new BufferedWriter(writer)) {

            String linea = String.join("\t",
                    p.getCodigo(),
                    p.getNombre(),
                    p.getMarca(),
                    p.getDescripcion(),
                    String.valueOf(p.getPrecio()),
                    String.valueOf(p.getCostoVenta()),
                    String.valueOf(p.getUnidades()),
                    p.isEstado() ? "true" : "false"
            );

            bw.write(linea);
            bw.newLine();
            bw.flush();
            return true;

        } catch (IOException ex) {
            System.out.println("Error al guardar el producto: " + ex.getMessage());
            return false;
        }
    }

    // Leer: detecta separador automáticamente
    public static List<Producto> leerProductos() {
        List<Producto> lista = new ArrayList<>();
        File f = new File(FILE_NAME);
        if (!f.exists()) {
            System.out.println("Archivo no existe: " + FILE_NAME);
            return lista;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(f))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;

                // detectar separador: tab si contiene \t, si no usar coma
                String[] datos;
                if (linea.contains("\t")) datos = linea.split("\t");
                else datos = linea.split(",");

                // recortar espacios
                for (int i = 0; i < datos.length; i++) datos[i] = datos[i].trim();

                if (datos.length >= 8) {
                    // parsear estado de forma resistente
                    String est = datos[7].toLowerCase();
                    boolean estado = est.equals("true") || est.equals("activo") || est.equals("1") || est.equals("si");

                    try {
                        Producto p = new Producto(
                                datos[0],
                                datos[1],
                                datos[2],
                                datos[3],
                                Double.parseDouble(datos[4]),
                                Double.parseDouble(datos[5]),
                                Integer.parseInt(datos[6]),
                                estado
                        );
                        lista.add(p);
                    } catch (NumberFormatException nfe) {
                        System.out.println("Linea con número inválido, se omite: " + linea);
                    }
                } else {
                    System.out.println("Linea con formato inválido (menos de 8 campos): " + linea);
                }
            }
        } catch (IOException e) {
            System.out.println("Error leyendo archivo: " + e.getMessage());
        }

        return lista;
    }
}





