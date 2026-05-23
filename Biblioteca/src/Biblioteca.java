import java.time.LocalDate;

public class Biblioteca {
    int cantLibros;
    public void consultsarLibro(String isbn){

    }
    public void consultarLibros(){
        for(int i=0;i<cantLibros;i++){
            System.out.println("-----------------------");
        }
    }

    public void prestarLibro(String isbn){

    }

    public void devolverLibro(String isbn, LocalDate fecha){

    }

    public void aplicarMulta(){
        
    }

    public static void main(String[] args) {
        Libro libro1 = new Libro("DUNE", "1234567890", true);
    }
}
