public class Libro {
    private String nombre;
    private String isbn;
    private boolean disponible;

    public  Libro(String nombre, String isbm, boolean disponible) {
        this.nombre = nombre;
        this.isbn = isbm;
        this.disponible = disponible;
    }

    public boolean esDisponible() {
        return disponible;
    }

    public void cambiarDisponibilidad(boolean disponible) {
        this.disponible = disponible;
    }

    public void mostrarInfo(){
        System.out.println("------------------------------\nNombre: "+nombre+"ISBN: "+isbn+"\n------------------------------");
    }

    @Override
    public String toString() {
        return "NOMBRE: " + this.nombre + " | ISBN: " + this.isbn;
    }



}
