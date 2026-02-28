import java.util.ArrayList;

public class Biblioteca {

    private ArrayList<Libro> libros;
    private ArrayList<Usuario> usuarios;
    private ArrayList<Prestamo> prestamos;

    private int contadorPrestamos;

    public Biblioteca() {
        this.libros = new ArrayList<Libro>();
        this.usuarios = new ArrayList<Usuario>();
        this.prestamos = new ArrayList<Prestamo>();
        this.contadorPrestamos = 1;
    }

    public void registrarLibro(Libro libro) {
        for (Libro l : libros) {
            if (l.getId_Lb().equals(libro.getId_Lb())) {
                System.out.println("Error: ya existe un libro con el ID " + libro.getId_Lb());
                return;
            }
        }
        libros.add(libro);
        System.out.println("Libro registrado: " + libro.getTitulo());
    }

    public void registrarUsuario(Usuario usuario) {
        for (Usuario u : usuarios) {
            if (u.getId_Us() == usuario.getId_Us()) {
                System.out.println("Error: ya existe un usuario con el ID " + usuario.getId_Us());
                return;
            }
        }
        usuarios.add(usuario);
        System.out.println("Usuario registrado: " + usuario.getNombre());
    }

    public Libro buscarLibro(String id_Lb) {
        for (Libro l : libros) {
            if (l.getId_Lb().equals(id_Lb)) {
                return l;
            }
        }
        return null;
    }

    public Usuario buscarUsuario(int id_Us) {
        for (Usuario u : usuarios) {
            if (u.getId_Us() == id_Us) {
                return u;
            }
        }
        return null;
    }

    public void realizarPrestamo(int idUsuario, String idLibro) {
        Usuario usuario = buscarUsuario(idUsuario);
        Libro libro = buscarLibro(idLibro);

        if (usuario == null) {
            System.out.println("Error: no existe un usuario con el ID " + idUsuario);
            return;
        }
        if (libro == null) {
            System.out.println("Error: no existe un libro con el ID " + idLibro);
            return;
        }
        if (!libro.estaDisponible()) {
            System.out.println("No hay ejemplares disponibles de: \"" + libro.getTitulo() + "\"");
            return;
        }
        if (!usuario.puedePrestar()) {
            System.out.println("El usuario " + usuario.getNombre() +
                               " ya tiene el maximo de prestamos activos (2).");
            return;
        }

        Prestamo nuevoPrestamo = new Prestamo(contadorPrestamos++, libro, usuario);
        libro.prestar();
        usuario.agregarPrestamo(nuevoPrestamo);
        prestamos.add(nuevoPrestamo);

        System.out.println("Prestamo realizado: \"" + libro.getTitulo() +
                           "\" -> " + usuario.getNombre() +
                           " (Prestamo #" + nuevoPrestamo.getIdPrestamo() + ")");
    }

    public void registrarDevolucion(int idPrestamo) {
        for (Prestamo p : prestamos) {
            if (p.getIdPrestamo() == idPrestamo) {
                p.registrarDevolucion();
                return;
            }
        }
        System.out.println("No se encontro el prestamo con ID: " + idPrestamo);
    }

    public void consultarLibros() {
        System.out.println("\n--- LIBROS REGISTRADOS ---");
        if (libros.isEmpty()) {
            System.out.println("No hay libros registrados.");
        } else {
            for (Libro l : libros) {
                l.mostrarInfo();
            }
        }
    }

    public void consultarUsuarios() {
        System.out.println("\n--- USUARIOS REGISTRADOS ---");
        if (usuarios.isEmpty()) {
            System.out.println("No hay usuarios registrados.");
        } else {
            for (Usuario u : usuarios) {
                u.mostrarInfo();
            }
        }
    }

    public void consultarPrestamos() {
        System.out.println("\n--- PRESTAMOS REGISTRADOS ---");
        if (prestamos.isEmpty()) {
            System.out.println("No hay prestamos registrados.");
        } else {
            for (Prestamo p : prestamos) {
                p.mostrarInfo();
            }
        }
    }

    public void generarReporte() {
        int activos = 0;
        for (Prestamo p : prestamos) {
            if (p.estaActivo()) {
                activos++;
            }
        }

        System.out.println("\n========== REPORTE GENERAL ==========");
        System.out.println("Total de libros registrados : " + libros.size());
        System.out.println("Total de usuarios registrados: " + usuarios.size());
        System.out.println("Total de prestamos realizados: " + prestamos.size());
        System.out.println("Prestamos activos actualmente: " + activos);
        System.out.println("======================================");
    }
}