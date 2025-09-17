package Model;

public class Juego {
    private String nombre;
    private Categoria categoria; // Relación con categoría

    public Juego(String nombre, Categoria categoria) {
        this.nombre = nombre;
        this.categoria = categoria;
    }

    public String getNombre() {
        return nombre;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    @Override
    public String toString() {
        return "Juego{" + "nombre='" + nombre + "', categoría=" + categoria.getNombre() + '}';
    }
}
