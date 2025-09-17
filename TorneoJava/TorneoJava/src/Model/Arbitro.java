package Model;

public class Arbitro {
    private String nombre;
    private int ID;

    public Arbitro(String nombre, int ID) {
        this.nombre = nombre;
        this.ID = ID;
    }

    public String getNombre() {
        return nombre;
    }

    public int getID() {
        return ID;
    }

    @Override
    public String toString() {
        return "Árbitro{" + "nombre='" + nombre + "', ID=" + ID + '}';
    }
}
