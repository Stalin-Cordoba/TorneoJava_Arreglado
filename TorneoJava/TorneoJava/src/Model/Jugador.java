package Model;

public class Jugador {
    private String nombre;
    private String alias;
    private int ranking;
    private Equipo equipo; // El jugador puede estar en un equipo o no.

    public Jugador(String nombre, String alias, int ranking) {
        this.nombre = nombre;
        this.alias = alias;
        this.ranking = ranking;
        this.equipo = null; // Inicialmente sin equipo
    }

    public String getNombre() {
        return nombre;
    }

    public String getAlias() {
        return alias;
    }

    public int getRanking() {
        return ranking;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setAlias(String alias) {
        this.alias = alias;
    }

    public void setRanking(int ranking) {
        this.ranking = ranking;
    }

    public void setEquipo(Equipo equipo) {
        this.equipo = equipo;
    }
}
