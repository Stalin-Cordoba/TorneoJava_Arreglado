package Model;

import java.util.ArrayList;
import java.util.List;

public class Equipo {
    private String nombreEquipo;
    private Jugador[] jugadores;

    public Equipo(String nombreEquipo, Jugador[] jugadores) {
        this.nombreEquipo = nombreEquipo;
        this.jugadores = jugadores;
    }

    public String getNombreEquipo() {
        return nombreEquipo;
    }

    public void setNombreEquipo(String nombreEquipo) {
        this.nombreEquipo = nombreEquipo;
    }

    public Jugador[] getJugadores() {
        return jugadores;
    }

    public void setJugadores(Jugador[] jugadores) {
        this.jugadores = jugadores;
    }
}
