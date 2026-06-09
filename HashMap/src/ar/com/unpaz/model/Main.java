package ar.com.unpaz.model;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AlumnoService servicio = new AlumnoServiceImpl();
        Scanner scanner = new Scanner(System.in);
        String opcion;
        cargarDatosDePrueba(servicio);

        do {
            System.out.println(" CONTROL DE ALUMNOS ");
            System.out.println("1. Registrar nuevo alumno");
            System.out.println("2. Listar todos los alumnos");
            System.out.println("3. Mostrar alumnos por carrera (Calcular)");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextLine(); 

            switch (opcion) {
                case "1" -> {
                    System.out.println("-- Alta de alumno --");
                    System.out.print("Legajo: ");
                    int legajo = scanner.nextInt();
                    scanner.nextLine(); 
                    System.out.print("Nombre completo: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Carrera: ");
                    String carrera = scanner.nextLine();

                    servicio.agregarAlumno(new Alumno(legajo, nombre, carrera));
                    System.out.println("Alumno registrado con éxito.");
                }
                case "2" -> servicio.listarAlumnos();
                case "3" -> servicio.mostrarContadorPorCarrera();
                case "0" -> System.out.println("Saliendo del sistema universitario...");
                default -> System.out.println("Opción inválida. Intente nuevamente.");
            }
        } while (!opcion.equals("0"));

        scanner.close();
    }

    private static void cargarDatosDePrueba(AlumnoService servicio) {
        // Carga de Sistemas (12)
        for (int i = 1; i <= 12; i++) servicio.agregarAlumno(new Alumno(100 + i, "Alumno S" + i, "Sistemas"));
        // Carga de Industrial (8)
        for (int i = 1; i <= 8; i++) servicio.agregarAlumno(new Alumno(200 + i, "Alumno I" + i, "Industrial"));
        // Carga de Civil (5)
        for (int i = 1; i <= 5; i++) servicio.agregarAlumno(new Alumno(300 + i, "Alumno C" + i, "Civil"));
        // Carga de Electrónica (10)
        for (int i = 1; i <= 10; i++) servicio.agregarAlumno(new Alumno(400 + i, "Alumno E" + i, "Electrónica"));
    }
}
