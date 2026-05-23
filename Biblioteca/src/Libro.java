public class Libro {
    private String nombre;
    private String isbn;
    private boolean disponible;

    public  Libro(String nombre, String isbn, boolean disponible) {
        this.nombre = nombre;
        this.isbn = isbn;
        this.disponible = disponible;
    }

    public String getIsbn() {
        return isbn;
    }

    public boolean esDisponible() {
        return disponible;
    }

    public void cambiarDisponibilidad(boolean disponible) {
        this.disponible = disponible;
    }

    @Override
    public String toString() {
        return "NOMBRE: " + this.nombre + " | ISBN: " + this.isbn + " DISPONIBLE: " + this.disponible;
    }



}
