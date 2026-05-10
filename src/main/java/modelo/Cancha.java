/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class Cancha {

    private int id;
    private String nombre;
    private String deporte;
    private int capacidad;

    // Constructor para registrar (sin id, la BD lo genera)
    public Cancha(String nombre, String deporte, int capacidad) {
        this.nombre = nombre;
        this.deporte = deporte;
        this.capacidad = capacidad;
    }

    // Constructor para leer desde BD (con id)
    public Cancha(int id, String nombre, String deporte, int capacidad) {
        this.id = id;
        this.nombre = nombre;
        this.deporte = deporte;
        this.capacidad = capacidad;
    }

    public int getId()           { return id; }
    public String getNombre()    { return nombre; }
    public String getDeporte()   { return deporte; }
    public int getCapacidad()    { return capacidad; }

    public void setNombre(String nombre)     { this.nombre = nombre; }
    public void setDeporte(String deporte)   { this.deporte = deporte; }
    public void setCapacidad(int capacidad)  { this.capacidad = capacidad; }

    @Override
    public String toString() {
        return String.format("[ID: %d] %-20s | %-10s | %d jugadores",
                id, nombre, deporte, capacidad);
    }
}
