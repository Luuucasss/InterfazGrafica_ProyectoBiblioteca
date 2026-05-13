import java.util.ArrayList;

public class Biblioteca {

    private ArrayList<MaterialBiblioteca> lista;

    public Biblioteca() {
        lista = new ArrayList<MaterialBiblioteca>();
    }

    public void agregarMaterial(MaterialBiblioteca m) {
        lista.add(m);
        System.out.println("Material agregado correctamente.");
    }

    public void listarMateriales() {
        if (lista.isEmpty()) {
            System.out.println("No hay materiales en la biblioteca.");
        } else {
            System.out.println("--- Materiales en la biblioteca ---");
            for (MaterialBiblioteca m : lista) {
                System.out.println(m);
            }
        }
    }

    public MaterialBiblioteca buscarPorTitulo(String titulo) {
        for (MaterialBiblioteca m : lista) {
            if (m.getTitulo().equalsIgnoreCase(titulo)) {
                return m;
            }
        }
        return null;
    }

    public void prestarMaterial(String titulo) {
        MaterialBiblioteca m = buscarPorTitulo(titulo);
        if (m == null) {
            System.out.println("No se encontro el material con titulo: " + titulo);
        } else {
            m.prestar();
        }
    }

    public void devolverMaterial(String titulo) {
        MaterialBiblioteca m = buscarPorTitulo(titulo);
        if (m == null) {
            System.out.println("No se encontro el material con titulo: " + titulo);
        } else {
            m.devolver();
        }
    }
}
