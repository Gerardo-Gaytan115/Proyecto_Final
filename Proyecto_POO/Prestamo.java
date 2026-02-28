import java.time.LocalDate;

public class Prestamo {

    private int idPrestamo;
    private Libro libro;
    private Usuario usuario;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion; 

    public Prestamo(int idPrestamo, Libro libro, Usuario usuario) {
        this.idPrestamo = idPrestamo;
        this.libro = libro;
        this.usuario = usuario;
        this.fechaPrestamo = LocalDate.now();
        this.fechaDevolucion = null;
    }

    public int getIdPrestamo() {
        return idPrestamo;
    }

    public Libro getLibro() {
        return libro;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    public boolean estaActivo() {
        return fechaDevolucion == null;
    }

    public void registrarDevolucion() {
        if (estaActivo()) {
            this.fechaDevolucion = LocalDate.now();
            libro.devolver();
            usuario.eliminarPrestamo(this);
            System.out.println("Devolucion registrada: \"" + libro.getTitulo() +
                               "\" por " + usuario.getNombre());
        } else {
            System.out.println("Este prestamo ya fue devuelto.");
        }
    }

    public void mostrarInfo() {
        String devolucion = (fechaDevolucion != null) ? fechaDevolucion.toString() : "Pendiente";
        System.out.println("Prestamo #" + idPrestamo +
                           " | Libro: " + libro.getTitulo() +
                           " | Usuario: " + usuario.getNombre() +
                           " | Fecha prestamo: " + fechaPrestamo +
                           " | Devolucion: " + devolucion);
    }
}