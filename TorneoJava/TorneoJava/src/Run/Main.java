package Run;

import Model.*;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Scanner entrada = new Scanner(System.in);

    public static void main(String[] args) {

        boolean confirmarSalir = false;
        String eleccion;

        // Aquí se almacena todos los torneos que se van haciendo
        ArrayList<Torneo> listaTorneos = new ArrayList<>();

        do {

            System.out.println("Bienvenidos al sistema épico de torneos\n");
            System.out.println("¿Qué desea hacer?\n");

            System.out.println("1) Crear Torneo");
            System.out.println("2) Ver Torneos");
            System.out.println("0) Salir");

            eleccion = entrada.nextLine();

            switch (eleccion) {

                case "1":

                    int idTorneo, cantPartidas, cantEquipos, cantJugadores;

                    System.out.println("Ingresa el nombre del torneo:");
                    String nombreTorneo = entrada.nextLine();

                    System.out.println("Ingresa el ID del torneo (tiene que ser de 4 dígitos o más):");
                    while (true) {
                        idTorneo = entrada.nextInt();
                        if (idTorneo < 1000) {
                            System.out.println("Ingrese un ID válido:");
                        } else {
                            break;
                        }
                    }

                    entrada.nextLine(); // limpiar buffer
                    System.out.println("Ingresa la fecha de inicio y de fin del torneo:");
                    String fechaIni = entrada.nextLine();
                    String fechaFin = entrada.nextLine();

                    System.out.println("Ingrese la cantidad de partidas que va a haber en el torneo:");
                    while (true) {
                        cantPartidas = entrada.nextInt();
                        if (cantPartidas <= 0) {
                            System.out.println("Ingrese una cantidad válida:");
                        } else {
                            break;
                        }
                    }

                    entrada.nextLine(); // limpiar buffer
                    System.out.println("Ingrese la cantidad de equipos que va a haber en el torneo:");
                    while (true) {
                        cantEquipos = entrada.nextInt();
                        if (cantEquipos <= 0) {
                            System.out.println("Ingrese una cantidad válida:");
                        } else {
                            break;
                        }
                    }

                    entrada.nextLine(); // limpiar buffer
                    System.out.println("Ingrese el nombre del juego del que se va a tratar el torneo:");
                    String nombreJuego = entrada.nextLine();
                    System.out.println("Ingrese la categoría del juego:");
                    String juegoCategoria = entrada.nextLine();

                    // Crear array de equipos
                    Equipo[] equipos = new Equipo[cantEquipos];
                    for (int i = 0; i < cantEquipos; i++) {
                        System.out.println("Ingrese el nombre del equipo " + (i + 1) + ":");
                        String nombreEquipo = entrada.nextLine();

                        System.out.println("Ingrese la cantidad de jugadores en el equipo:");
                        cantJugadores = entrada.nextInt();
                        entrada.nextLine(); // limpiar buffer

                        // Crear array de jugadores
                        Jugador[] jugadores = new Jugador[cantJugadores];
                        for (int j = 0; j < cantJugadores; j++) {
                            System.out.println("Ingrese el nombre del jugador " + (j + 1) + ":");
                            String nombreJugador = entrada.nextLine();

                            System.out.println("Ingrese el alias del jugador " + (j + 1) + ":");
                            String aliasJugador = entrada.nextLine();

                            System.out.println("Ingrese el ranking del jugador " + (j + 1) + ":");
                            int rankingJugador = entrada.nextInt();
                            entrada.nextLine(); // limpiar buffer

                            jugadores[j] = new Jugador(nombreJugador, aliasJugador, rankingJugador);
                        }

                        equipos[i] = new Equipo(nombreEquipo, jugadores);

                        // Asignar este equipo a cada jugador
                        for (Jugador j : jugadores) {
                            j.setEquipo(equipos[i]);
                        }
                    }

                    // Crear el torneo con partidas vacías
                    Partida[] partidas = new Partida[cantPartidas];
                    Torneo nuevoTorneo = new Torneo(nombreTorneo, idTorneo, fechaIni, fechaFin, partidas, equipos, nombreJuego, juegoCategoria);

                    listaTorneos.add(nuevoTorneo);
                    System.out.println("Torneo creado exitosamente!\n");
                    break;

                case "2":
                    // Aquí es para ver todos los torneos creados

                    for (Torneo torneo : listaTorneos) {

                        System.out.println("\nNombre: "+ torneo.getNombre());
                        System.out.println("ID: " + torneo.getId());
                        System.out.println("Fecha de Inicio: " + torneo.getFechaInicio());
                        System.out.println("Fecha de Fin: " + torneo.getFechaInicio());
                        System.out.println("N° de Partidas: " + torneo.getPartidas().length);
                        System.out.println("Equipos a jugar:");
                        for (Equipo equipo : torneo.getEquipos()) {

                            System.out.print(equipo.getNombreEquipo() + ",");
                        }
                        System.out.println("\nJuego: " +  torneo.getJuego());
                        System.out.println("Categoría del juego: " + torneo.getCategoria());
                    }
                    break;

                case "0":
                    confirmarSalir = true;
                    break;

                default:
                    System.out.println("Ingrese una opción correcta");
            }

        } while (!confirmarSalir);
    }


}

