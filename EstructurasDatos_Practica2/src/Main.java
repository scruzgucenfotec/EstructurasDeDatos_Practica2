import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("""
        ======================================
                   ARBOL B+ EN JAVA
        ======================================
        """);

        int orden;

        do {
            System.out.print("Ingrese el orden del árbol (debe ser mayor o igual a 3): ");

            orden = scanner.nextInt();

            if (orden < 3) {
                System.out.println("Error: el orden debe ser mayor o igual a 3.\n");
            }
        } while (orden < 3);

        ArbolBMas arbol = new ArbolBMas(orden);

        menu(arbol, scanner);
        scanner.close();
    }

    // Menú principal del programa
    public static void menu(ArbolBMas arbol, Scanner scanner) {

        int opcion;
        do {
            System.out.print("""
                
                ======================================
                          MENU PRINCIPAL
                ======================================
                
                1. Insertar una clave
                2. Eliminar una clave
                3. Buscar una clave
                4. Imprimir el árbol
                5. Recorrer por rango
                0. Salir
                
                ======================================
                Seleccione una opción:
                """);
            opcion = scanner.nextInt();

            //PROCESAR OPCION
            switch (opcion) {
                case 1:
                    //Insertar clave
                    System.out.print("Ingrese la clave a insertar: ");
                    int claveInsertar = scanner.nextInt();

                    if (arbol.buscar(claveInsertar)) {
                        System.out.println("La clave ya existe en el árbol.");
                    } else {
                        arbol.insertar(claveInsertar);
                        System.out.println("Clave insertada correctamente.");
                    }
                    break;
                case 2:
                    //Eliminar clave
                    System.out.print("Ingrese la clave a eliminar: ");

                    int claveEliminar = scanner.nextInt();

                    //Si se encuentra la clave, se elimina.
                    if (arbol.buscar(claveEliminar)) {
                        arbol.eliminar(claveEliminar);
                        System.out.println("Clave eliminada correctamente.");
                    } else {
                        System.out.println("La clave no existe en el árbol.");
                    }
                    break;
                case 3:
                    //Buscar clave
                    System.out.print("Ingrese la clave a buscar: ");
                    int claveBuscar = scanner.nextInt();

                    if (arbol.buscar(claveBuscar)) {
                        System.out.println("La clave existe en el árbol.");
                    } else {
                        System.out.println("La clave no existe en el árbol.");
                    }
                    break;
                case 4:
                    //Imprimir arbol
                    System.out.println("\nESTRUCTURA DEL ARBOL");
                    arbol.imprimirArbol();
                    break;
                case 5:
                    //Recorrer por rango
                    System.out.print("Ingrese el inicio del rango: ");
                    int inicio = scanner.nextInt();

                    System.out.print("Ingrese el fin del rango: ");
                    int fin = scanner.nextInt();

                    List<String> datosRango = arbol.recorrerPorRango(inicio, fin);

                    System.out.println("\nELEMENTOS RECORRIDOS");
                    if (datosRango.isEmpty()) {
                        System.out.println("No hay elementos en el rango indicado.");
                    } else {
                        for (String dato : datosRango) {
                            System.out.println(dato);
                        }
                    }
                    break;
                case 0:
                    //Salir
                    System.out.println("Programa finalizado.");
                    break;
                default:
                    //Opcion invalida
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }
}