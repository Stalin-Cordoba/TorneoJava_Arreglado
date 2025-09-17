package Model;

public class Categoria {
    private String nombre;
    private int ID;

    public Categoria(String nombre, int ID) {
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
        return "Categoría{" + "nombre='" + nombre + "', ID=" + ID + '}';
    }
}

