package com.david.taller;

import java.util.ArrayDeque;
import java.util.Deque;

public class Entrenador {

    private String nombre;
    private Categoria categoria;
    private Equipo equipo;
    private Deque<Jugador> jugadores;

    // Constructor vacío
    public Entrenador() {
        jugadores = new ArrayDeque<>();
    }

    // Constructor con parámetros
    public Entrenador(String nombre, Categoria categoria, Equipo equipo) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.equipo = equipo;
        this.jugadores = new ArrayDeque<>();
    }

    // Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public void setEquipo(Equipo equipo) {
        this.equipo = equipo;
    }

    public void setJugadores(Deque<Jugador> jugadores) {
        this.jugadores = jugadores;
    }

    // Getter (lo vas a necesitar)
    public Deque<Jugador> getJugadores() {
        return jugadores;
    }
}