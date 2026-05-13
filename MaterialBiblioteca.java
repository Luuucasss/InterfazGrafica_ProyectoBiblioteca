public abstract class MaterialBiblioteca implements Prestable {

    protected String titulo;
    protected int anio;
    protected boolean prestado;

    public MaterialBiblioteca(String titulo, int anio) {
        this.titulo = titulo;
        this.anio = anio;
        this.prestado = false;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isPrestado() {
        return prestado;
    }

    @Override
    public String toString() {
        return "Titulo: " + titulo + " | Anio: " + anio + " | Prestado: " + (prestado ? "Si" : "No");
    }
}
