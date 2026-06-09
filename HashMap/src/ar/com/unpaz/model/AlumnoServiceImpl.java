package ar.com.unpaz.model;

import java.util.ArrayList;
import java.util.HashMap;

public class AlumnoServiceImpl implements AlumnoService {
    private ArrayList<Alumno> listaAlumnos = new ArrayList<>();

    public void agregarAlumno(Alumno alumno) {
        listaAlumnos.add(alumno);
    }

    public void listarAlumnos() {
        if (listaAlumnos.isEmpty()) {
            System.out.println("No hay alumnos registrados en el sistema.");
            return;
        }

        System.out.println("--- Lista de Alumnos ---");
        listaAlumnos.stream().forEach(a -> System.out.println(a));
    }

    public void mostrarContadorPorCarrera() {
        if (listaAlumnos.isEmpty()) {
            System.out.println("No hay datos cargados para calcular estadísticas por carrera.");
            return;
        }
        HashMap<String, Integer> contadorCarreras = new HashMap<>();

        for (Alumno a : listaAlumnos) {
            String carrera = a.getCarrera();

            if (contadorCarreras.containsKey(carrera)) {
                int cantidadActual = contadorCarreras.get(carrera);
                contadorCarreras.put(carrera, cantidadActual + 1);
            } else {
                contadorCarreras.put(carrera, 1);
            }
        }

        System.out.println("-- Alumnos por carrera--");
        contadorCarreras.forEach((k, v) -> System.out.println(k + ": " + v));
    }
}