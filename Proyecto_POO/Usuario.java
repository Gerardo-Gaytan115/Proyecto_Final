import java.util.ArrayList;

public class Usuario {

    private int id_Us;
    private String nombre;
    private ArrayList<Prestamo> prestamos;

    private static final int MAX_PRESTAMOS = 2;

    public Usuario(int id_Us, String nombre) {
        this.id_Us = id_Us;
        this.nombre = nombre;
        this.prestamos = new ArrayList<Prestamo>();
    }

    public int getId_Us() {
        return id_Us;
    }

    public String getNombre() {
        return nombre;
    }

    public ArrayList<Prestamo> getPrestamos() {
        return prestamos;
    }

    public boolean puedePrestar() {
        return prestamos.size() < MAX_PRESTAMOS;
    }

    public void agregarPrestamo(Prestamo prestamo) {
        prestamos.add(prestamo);
    }

    public void eliminarPrestamo(Prestamo prestamo) {
        prestamos.remove(prestamo);
    }

    public void mostrarInfo() {
        System.out.println("ID: " + id_Us +
                           " | Nombre: " + nombre +
                           " | Prestamos activos: " + prestamos.size() +
                           "/" + MAX_PRESTAMOS);
    }
}