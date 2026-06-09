package ar.com.unpaz.model;

public class Alumno {
    private int legajo;
    private String nombre;
    private String carrera;

    public Alumno(int legajo, String nombre, String carrera) {
        this.legajo = legajo;
        this.nombre = nombre;
        this.carrera = carrera;
    }

    public int getLegajo() { return legajo; }
    public String getNombre() { return nombre; }
    public String getCarrera() { return carrera; }

    public void setLegajo(int legajo) { this.legajo = legajo; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setCarrera(String carrera) { this.carrera = carrera; }

    @Override
    public String toString() {
        return "Alumno [Legajo=" + legajo + ", Nombre=" + nombre + ", Carrera=" + carrera + "]";
    }

	}
