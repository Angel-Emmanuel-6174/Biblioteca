import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    public static Libro consultsarLibro(List<Libro> lista, String isbn){
        for(Libro libro:lista){
            if(libro.getIsbn().equals(isbn)){
                System.out.println("¡LIBRO ENCONTRADO!");
                System.out.println(libro.toString());
                return libro;
            }else {
                System.out.println("NO SE ENCONTRO NINGUN LIBRO!");
                return null;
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

    public static void prestarLibro(List<Libro>lista, String isbn){
        for(Libro libro:lista){
            if(libro.getIsbn().equals(isbn)){
                if(libro.esDisponible()==true){
                    System.out.println("***LIBRO PRESTADO***");
                    System.out.println(libro.toString());
                    libro.cambiarDisponibilidad(false);
                }else {
                    System.out.println("//LIBRO NO DISPONIBLE!//");
                }
            }
        }
    }

    public static void devolverLibro(List<Libro> lista, String isbn, LocalDate fecha){
        for(Libro libro:lista){
            if(libro.getIsbn().equals(isbn)){
                System.out.println("***¡LIBRO DEVUELTO!***");
                System.out.println(libro.toString());
            }else {
                System.out.println("No se encontró ningún libro");
            }
        }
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

        //consultarLibros(libros);
        consultsarLibro(libros, "1234567890");
        prestarLibro(libros, "1234567890");

    }
}
