public class Libro {
    private String nombre;
    private String isbm;
    private boolean disponible;

    public  Libro(String nombre, String isbm, boolean disponible) {
        this.nombre = nombre;
        this.isbm = isbm;
        this.disponible = disponible;
    }

    public boolean esDisponible() {
        return disponible;
    }

    public void cambiarDisponibilidad(boolean disponible) {
        this.disponible = disponible;
    }

    public void mostrarInfo(){
        System.out.println("Nombre: "+nombre);
        System.out.println("ISBM: "+isbm);
    }

}
