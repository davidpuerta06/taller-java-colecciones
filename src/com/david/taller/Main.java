package com.david.taller;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Stack;

public class Main {
    public static void main(String[] args) {

        // Crear jugadores
        Jugador j1 = new Jugador("David", Categoria.JUNIOR, Equipo.ENVIGADO);
        Jugador j2 = new Jugador("Felipe", Categoria.JUNIOR, Equipo.ENVIGADO);
        Jugador j3 = new Jugador("Lucho", Categoria.JUNIOR, Equipo.ENVIGADO);
        Jugador j4 = new Jugador("Sebastian", Categoria.JUNIOR, Equipo.ENVIGADO);
        Jugador j5 = new Jugador("Lamine", Categoria.JUNIOR, Equipo.ENVIGADO);

        // Agregar goles
        j1.agregarGoles(1);
        j1.agregarGoles(2);
        j1.agregarGoles(0);
        j1.agregarGoles(1);
        j1.agregarGoles(3);

        j2.agregarGoles(0);
        j2.agregarGoles(1);
        j2.agregarGoles(1);
        j2.agregarGoles(2);
        j2.agregarGoles(0);

        j3.agregarGoles(2);
        j3.agregarGoles(2);
        j3.agregarGoles(1);
        j3.agregarGoles(0);
        j3.agregarGoles(1);

        j4.agregarGoles(1);
        j4.agregarGoles(0);
        j4.agregarGoles(2);
        j4.agregarGoles(1);
        j4.agregarGoles(1);

        j5.agregarGoles(3);
        j5.agregarGoles(1);
        j5.agregarGoles(0);
        j5.agregarGoles(2);
        j5.agregarGoles(1);

        // Stack
        Stack<Jugador> jugadores = new Stack<>();
        jugadores.push(j1);
        jugadores.push(j2);
        jugadores.push(j3);
        jugadores.push(j4);
        jugadores.push(j5);

        // Entrenador
        Entrenador entrenador = new Entrenador("Profesor Lopez", Categoria.JUNIOR, Equipo.ENVIGADO);

        // Deque
        Deque<Jugador> dequeJugadores = new ArrayDeque<>(jugadores);
        entrenador.setJugadores(dequeJugadores);

        System.out.println("=== PUNTO 1 COMPLETO ===");

        // PUNTO 2
        System.out.println("\nLista de jugadores (Stack):");

        var listIterator = jugadores.listIterator();
        while (listIterator.hasNext()) {
            Jugador jugadorActual = listIterator.next();
            System.out.println("Nombre: " + jugadorActual.getNombre()
                    + " | Categoria: " + jugadorActual.getCategoria()
                    + " | Equipo: " + jugadorActual.getEquipo());
        }

        System.out.println("\nJugadores del entrenador (Deque):");

        var iterator = entrenador.getJugadores().iterator();
        while (iterator.hasNext()) {
            Jugador jugadorActual = iterator.next();
            System.out.println("Nombre: " + jugadorActual.getNombre()
                    + " | Categoria: " + jugadorActual.getCategoria()
                    + " | Equipo: " + jugadorActual.getEquipo());
        }

        // PUNTO 3
        System.out.println("\nJugadores del equipo NACIONAL:");

        dequeJugadores.stream()
                .filter(j -> j.getEquipo() == Equipo.NACIONAL)
                .forEach(j -> System.out.println(j.getNombre()));

        // PUNTO 4
        java.util.function.Function<Jugador, Integer> sumarGoles = jugador -> {
            int suma = 0;
            for (int gol : jugador.getGoles()) {
                suma += gol;
            }
            return suma;
        };

        // PUNTO 5
        System.out.println("\nTotal de goles de un jugador:");
        j1.verTotalGoles(sumarGoles);
    }
}