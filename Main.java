import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();
        int opcion;

        do {
            System.out.println("\n===== GESTOR DE BIBLIOTECA =====");
            System.out.println("1) Agregar libro");
            System.out.println("2) Listar materiales");
            System.out.println("3) Buscar por titulo");
            System.out.println("4) Prestar material");
            System.out.println("5) Devolver material");
            System.out.println("6) Salir");
            System.out.print("Ingrese una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el titulo: ");
                    String titulo = sc.nextLine();
                    System.out.print("Ingrese el anio: ");
                    int anio = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Ingrese el autor: ");
                    String autor = sc.nextLine();
                    Libro libro = new Libro(titulo, anio, autor);
                    biblioteca.agregarMaterial(libro);
                    break;

                case 2:
                    biblioteca.listarMateriales();
                    break;

                case 3:
                    System.out.print("Ingrese el titulo a buscar: ");
                    String tituloBuscar = sc.nextLine();
                    MaterialBiblioteca resultado = biblioteca.buscarPorTitulo(tituloBuscar);
                    if (resultado == null) {
                        System.out.println("No se encontro ningun material con ese titulo.");
                    } else {
                        System.out.println("Material encontrado: " + resultado);
                    }
                    break;

                case 4:
                    System.out.print("Ingrese el titulo a prestar: ");
                    String tituloPrestar = sc.nextLine();
                    biblioteca.prestarMaterial(tituloPrestar);
                    break;

                case 5:
                    System.out.print("Ingrese el titulo a devolver: ");
                    String tituloDevolver = sc.nextLine();
                    biblioteca.devolverMaterial(tituloDevolver);
                    break;

                case 6:
                    System.out.println("Saliendo del sistema. Hasta luego!");
                    break;

                default:
                    System.out.println("Opcion invalida. Por favor ingrese una opcion del 1 al 6.");
                    break;
            }

        } while (opcion != 6);

        sc.close();
    }
}
