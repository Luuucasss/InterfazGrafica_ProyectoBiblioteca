public class Libro extends MaterialBiblioteca {

    private String autor;

    public Libro(String titulo, int anio, String autor) {
        super(titulo, anio);
        this.autor = autor;
    }

    @Override
    public void prestar() {
        if (prestado) {
            System.out.println("El libro '" + titulo + "' ya esta prestado.");
        } else {
            prestado = true;
            System.out.println("Libro '" + titulo + "' prestado con exito.");
        }
    }

    @Override
    public void devolver() {
        if (!prestado) {
            System.out.println("El libro '" + titulo + "' no estaba prestado.");
        } else {
            prestado = false;
            System.out.println("Libro '" + titulo + "' devuelto con exito.");
        }
    }

    @Override
    public String toString() {
        return super.toString() + " | Autor: " + autor;
    }
}
