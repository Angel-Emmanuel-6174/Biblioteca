import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    public static Libro consultsarLibro(List<Libro> lista, String isbn){
        for(Libro libro:lista){
            if(libro.getIsbn().equals(isbn)){
                return libro;
            }
        }
        return null;
    }
    public static void consultarLibros(List<Libro> lista){
        System.out.println("***LISTA DE LIBROS***");
        for(Libro libro:lista) {
            System.out.println(libro.toString());
        }
    }

    public void prestarLibro(String isbn){

    }

    public void devolverLibro(String isbn, LocalDate fecha){

    }

    public void aplicarMulta(){

    }

    public static void main(String[] args) {
        List<Libro> libros = new ArrayList<>();

        libros.add(new Libro("DUNE", "1234567890", true));
        libros.add(new Libro("DUNE MESSIAH", "1122334455", true));
        libros.add(new Libro("CHILDRENS OF DUNE", "6677889900", true));
        libros.add(new Libro("GOD EMPEROR OF DUNE", "0011001100", true));
        libros.add(new Libro("HERETICS OF DUNE", "6699669966", false));
        libros.add(new Libro("DUNE CHAPTERHOUSE", "BB00EE99AA", false));

        consultarLibros(libros);
        Libro libroEncontrado = consultsarLibro(libros, "1234567890");
        if (libroEncontrado != null) {
            System.out.println("¡Libro encontrado!");
            System.out.println(libroEncontrado.toString());
        } else {
            System.out.println("No se encontró ningún libro");
        }
    }
}
