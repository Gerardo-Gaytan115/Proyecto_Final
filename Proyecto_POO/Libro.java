
public class Libro {

    private String id_Lb;
    private String titulo;
    private String autor;
    private int totalEjemplares;
    private int ejemplaresDisponibles;

    public Libro(String id_Lb, String titulo, String autor, int totalEjemplares) {
        this.id_Lb = id_Lb;
        this.titulo = titulo;
        this.autor = autor;
        this.totalEjemplares = totalEjemplares;
        this.ejemplaresDisponibles = totalEjemplares;
    }

    public String getId_Lb() {
        return id_Lb;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getTotalEjemplares() {
        return totalEjemplares;
    }

    public int getEjemplaresDisponibles() {
        return ejemplaresDisponibles;
    }

    public void prestar() {
        if (estaDisponible()) {
            ejemplaresDisponibles--;
        }
    }

    public void devolver() {
        if (ejemplaresDisponibles < totalEjemplares) {
            ejemplaresDisponibles++;
        }
    }

    public boolean estaDisponible() {
        return ejemplaresDisponibles > 0;
    }

    public void mostrarInfo() {
        System.out.println("ID: " + id_Lb +
                           " | Titulo: " + titulo +
                           " | Autor: " + autor +
                           " | Disponibles: " + ejemplaresDisponibles +
                           "/" + totalEjemplares);
    }
}