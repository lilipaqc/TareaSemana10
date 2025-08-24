/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package inventariomejorado;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author USER
 */
public class InventarioMejorado {

    public static void main(String[] args) {
        
        Inventario inventario = new Inventario();
        Scanner scanner = new Scanner(System.in);
        int opcion;

        //bucle para mostrar el menú varias veces
        do {
            mostrarMenu();
            try {
                opcion = scanner.nextInt();
                scanner.nextLine();
                
                //aqui ejecuta la acción según la opción elegida.
                switch (opcion) {
                    case 1:
                        agregarProducto(inventario, scanner);
                        break;
                    case 2:
                        listarProductos(inventario);
                        break;
                    case 3:
                        actualizarProducto(inventario, scanner);
                        break;
                    case 4:
                        eliminarProducto(inventario, scanner);
                        break;
                    case 5:
                        System.out.println("Saliendo del programa.");
                        break;
                    default:
                        System.out.println("La opción no es válida. Por favor, intenta otra vez.");
                }
            } catch (InputMismatchException e) {
                //manejo en caso de error si el usuario no ingresa un numero
                System.out.println("Entrada no válida. Por favor, ingrese un número.");
                scanner.nextLine();
                opcion = 0;
            }
        } while (opcion != 5);

        scanner.close();
    }

    //muestra las opciones del menú
    private static void mostrarMenu() {
        System.out.println("\n--- Sistema de Gestión de Inventario ---");
        System.out.println("1. Agregar producto");
        System.out.println("2. Listar productos");
        System.out.println("3. Actualizar producto");
        System.out.println("4. Eliminar producto");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opción: ");
    }

    //Permite al usuario agregar un producto si lo desea
    private static void agregarProducto(Inventario inventario, Scanner scanner) {
        System.out.print("Ingrese el nombre del producto: ");
        String nombre = scanner.nextLine();
        System.out.print("Ingrese la cantidad: ");
        int cantidad = scanner.nextInt();
        System.out.print("Ingrese el precio: ");
        double precio = scanner.nextDouble();
        scanner.nextLine();

        inventario.agregarProducto(new Producto(nombre, cantidad, precio));
    }

    //aqui se llama al método para listar los productos
    private static void listarProductos(Inventario inventario) {
        inventario.listarProductos();
    }

    //en caso de que se necesite actualizar un producto
    private static void actualizarProducto(Inventario inventario, Scanner scanner) {
        System.out.print("Ingrese el nombre del producto a actualizar: ");
        String nombre = scanner.nextLine();
        System.out.print("Ingrese la nueva cantidad: ");
        int nuevaCantidad = scanner.nextInt();
        System.out.print("Ingrese el nuevo precio: ");
        double nuevoPrecio = scanner.nextDouble();
        scanner.nextLine();

        inventario.actualizarProducto(nombre, nuevaCantidad, nuevoPrecio);
    }

    //permite al usuario eliminar un producto
    private static void eliminarProducto(Inventario inventario, Scanner scanner) {
        System.out.print("Ingrese el nombre del producto a eliminar: ");
        String nombre = scanner.nextLine();
        inventario.eliminarProducto(nombre);
    }
}



