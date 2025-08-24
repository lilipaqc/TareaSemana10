/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inventariomejorado;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * @author USER
 */
public class Inventario {
    
    private List<Producto> productos;
    //nombre del archivo es inventario.txt
    private static final String ARCHIVO_INVENTARIO = "inventario.txt";

    //constructor que carga el inventario del archivo
    public Inventario() {
        this.productos = new ArrayList<>();
        cargarInventario();
    }

    //carga los productos del archivo
    private void cargarInventario() {
        try (BufferedReader br = new BufferedReader(new FileReader(ARCHIVO_INVENTARIO))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                // Separa la línea de texto en partes usando la coma
                String[] partes = linea.split(",");
                if (partes.length == 3) {
                    String nombre = partes[0];
                    int cantidad = Integer.parseInt(partes[1]);
                    double precio = Double.parseDouble(partes[2]);
                    productos.add(new Producto(nombre, cantidad, precio));
                }
            }
            System.out.println("Inventario cargado exitosamente desde el archivo de texto.");
        } catch (FileNotFoundException e) {
            System.out.println("El archivo de inventario no existe. Se creará uno nuevo.");
            guardarInventario(); //crea el archivo vacío
        } catch (IOException | NumberFormatException e) {
            System.err.println("Hubo un error al cargar el inventario: " + e.getMessage());
        }
    }

    //se guarda todos los productos en el archivo
    public void guardarInventario() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO_INVENTARIO))) {
            for (Producto p : productos) {
                // Escribe los datos de cada producto en una nueva línea
                bw.write(p.getNombre() + "," + p.getCantidad() + "," + p.getPrecio());
                bw.newLine();
            }
            System.out.println("Inventario guardado exitosamente en el archivo de texto.");
        } catch (IOException e) {
            System.err.println("Hubo un error al guardar el inventario: " + e.getMessage());
        }
    }

    //métodos para manejar los productos y guardar cambios
    public void agregarProducto(Producto producto) {
        productos.add(producto);
        guardarInventario();
    }

    public Producto buscarProducto(String nombre) {
        for (Producto p : productos) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                return p;
            }
        }
        return null;
    }

    public void eliminarProducto(String nombre) {
        Producto p = buscarProducto(nombre);
        if (p != null) {
            productos.remove(p);
            System.out.println("Producto " + nombre + " eliminado.");
            guardarInventario();
        } else {
            System.out.println("El producto no fue encontrado.");
        }
    }

    public void listarProductos() {
        if (productos.isEmpty()) {
            System.out.println("El inventario está vacío.");
        } else {
            for (Producto p : productos) {
                System.out.println(p);
            }
        }
    }
    public void actualizarProducto(String nombre, int nuevaCantidad, double nuevoPrecio) {
        Producto p = buscarProducto(nombre);
        if (p != null) {
            p.setCantidad(nuevaCantidad);
            p.setPrecio(nuevoPrecio);
            System.out.println("Producto " + nombre + " actualizado.");
            guardarInventario();
        } else {
            System.out.println("Producto no encontrado.");
        }
    }
}


