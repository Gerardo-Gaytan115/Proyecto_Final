import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Biblioteca biblioteca = new Biblioteca();
        Scanner scanner = new Scanner(System.in);
        int opcion;

        System.out.println("=== SISTEMA DE GESTION DE BIBLIOTECA ===");
        do {
            System.out.println("\n--- MENU PRINCIPAL ---");
            System.out.println("1. Registrar libro");
            System.out.println("2. Registrar usuario");
            System.out.println("3. Realizar prestamo");
            System.out.println("4. Registrar devolucion");
            System.out.println("5. Consultar libros");
            System.out.println("6. Consultar usuarios");
            System.out.println("7. Consultar prestamos");
            System.out.println("8. Generar reporte");
            System.out.println("0. Salir");
            System.out.print("Elige una opcion: ");

            opcion = scanner.nextInt();
            scanner.nextLine(); 

            switch (opcion) {

                case 1:
                    System.out.println("\n-- Registrar Libro --");
                    System.out.print("ID del libro: ");
                    String idLibro = scanner.nextLine();

                    System.out.print("Titulo: ");
                    String titulo = scanner.nextLine();

                    System.out.print("Autor: ");
                    String autor = scanner.nextLine();

                    System.out.print("Numero de ejemplares: ");
                    int ejemplares = scanner.nextInt();
                    scanner.nextLine();

                    Libro nuevoLibro = new Libro(idLibro, titulo, autor, ejemplares);
                    biblioteca.registrarLibro(nuevoLibro);
                    break;

                case 2:
                    System.out.println("\n-- Registrar Usuario --");
                    System.out.print("ID del usuario (numero): ");
                    int idUsuario = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine();

                    Usuario nuevoUsuario = new Usuario(idUsuario, nombre);
                    biblioteca.registrarUsuario(nuevoUsuario);
                    break;

                case 3:
                    System.out.println("\n-- Realizar Prestamo --");
                    System.out.print("ID del usuario: ");
                    int idUs = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("ID del libro: ");
                    String idLb = scanner.nextLine();

                    biblioteca.realizarPrestamo(idUs, idLb);
                    break;

                case 4:
                    System.out.println("\n-- Registrar Devolucion --");
                    System.out.print("ID del prestamo: ");
                    int idPrestamo = scanner.nextInt();
                    scanner.nextLine();

                    biblioteca.registrarDevolucion(idPrestamo);
                    break;

                case 5:
                    biblioteca.consultarLibros();
                    break;

                case 6:
                    biblioteca.consultarUsuarios();
                    break;

                case 7:
                    biblioteca.consultarPrestamos();
                    break;

                case 8:
                    biblioteca.generarReporte();
                    break;

                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opcion no valida. Intenta de nuevo.");
                    break;
            }

        } while (opcion != 0);

        scanner.close();
    }
}