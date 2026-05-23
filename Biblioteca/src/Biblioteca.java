import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Biblioteca {
    public static Libro consultsarLibro(List<Libro> lista, String isbn){
        for(Libro libro:lista){
            if(libro.getIsbn().equals(isbn)){
                System.out.println("***¡LIBRO ENCONTRADO!***");
                System.out.println(libro.toString());
                return libro;
            }
        }
        System.out.println("//LIBRO NO ENCONTRADO");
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
                    System.out.println(libro.toString());
                }
            }
        }
    }

    public static void devolverLibro(List<Libro> lista, String isbn, LocalDate fecha){
        for(Libro libro:lista){
            if(libro.getIsbn().equals(isbn)){
                if(libro.esDisponible()==false){
                    System.out.println("***¡LIBRO DEVUELTO!***");
                    System.out.println(libro.toString());
                    libro.cambiarDisponibilidad(true);
                    if(LocalDate.now().isAfter(fecha)){
                        aplicarMulta();
                    }
                }else {
                    System.out.println("//EL LIBRO NO HA SIDO PRESTADO!//");
                }
            }
        }
    }

    public static void aplicarMulta(){
        System.out.println("***ENTREGADO FUERA DEL PLAZO!***\n//MULTA:$100//");
    }

    public static void main(String[] args) {
        Scanner sc = new  Scanner(System.in);
        List<Libro> libros = new ArrayList<>();

        libros.add(new Libro("DUNE", "1234567890", true));
        libros.add(new Libro("DUNE MESSIAH", "1122334455", true));
        libros.add(new Libro("CHILDRENS OF DUNE", "6677889900", true));
        libros.add(new Libro("GOD EMPEROR OF DUNE", "0011001100", true));
        libros.add(new Libro("HERETICS OF DUNE", "6699669966", false));
        libros.add(new Libro("DUNE CHAPTERHOUSE", "BB00EE99AA", false));
        int opc;
        String s, isbn;
        do {
            System.out.println("*****MENU*****\n1.CONSULTAR LIBROS.\n2.CONSULTAR LIBRO.\n3.PRESTAR LIBRO.\n4.DEVOLVER LIBRO.\n5.SALIR.");
             opc = sc.nextInt();
             switch (opc) {
                 case 1:
                     consultarLibros(libros);
                     System.out.println("'ANY KEY' PARA SALIR.");
                     s = sc.next();
                 break;
                 case 2:
                     System.out.println("***INGRESE EL ISBN DEL LIBRO***");
                     isbn = sc.next();
                     consultsarLibro(libros, isbn);
                     System.out.println("'ANY KEY' PARA SALIR.");
                     s = sc.next();
                 break;
                 case 3:
                     System.out.println("***INGRESE EL ISBN DEL LIBRO A PRESTAR***");
                     isbn = sc.next();
                     prestarLibro(libros, isbn);
                     System.out.println("'ANY KEY' PARA SALIR.");
                     s = sc.next();
                 break;
                 case 4:
                     System.out.println("***INGRESE EL ISBN DEL LIBRO A DEVOLVER***");
                     isbn = sc.next();
                     System.out.println("***INGRESE EL AÑO LIMITE DEL PRESTAMO*** [202X]");
                     int year = sc.nextInt();
                     System.out.println("***INGRESE EL MES LIMITE DEL PRESTAMO*** [X]");
                     int mes = sc.nextInt();
                     System.out.println("***INGRESE EL DIA LIMITE DEL PRESTAMO*** [X]");
                     int dia = sc.nextInt();
                     devolverLibro(libros, isbn, LocalDate.of(year, mes, dia));
                     System.out.println("'ANY KEY' PARA SALIR.");
                     s = sc.next();
                 break;
                 case 5: System.out.println("ADIOS!"); break;

             }
        }while(opc != 5);

    }
}
