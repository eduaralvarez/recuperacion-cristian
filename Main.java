import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<Persona> personas = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int opcion;

        do {
            System.out.println("\n===== GESTIÓN DE CURSOS EN LÍNEA =====");
            System.out.println("1. Registrar Estudiante");
            System.out.println("2. Registrar Instructor");
            System.out.println("3. Consultar persona por identificación");
            System.out.println("4. Mostrar todas las personas");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1:
                    registrarEstudiante();
                    break;
                case 2:
                    registrarInstructor();
                    break;
                case 3:
                    consultarPersona();
                    break;
                case 4:
                    mostrarTodos();
                    break;
                case 0:
                    System.out.println("Saliendo del sistema. ¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }

        } while (opcion != 0);
    }

    static void registrarEstudiante() {
        System.out.println("\n--- Registrar Estudiante ---");

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine().trim();

        System.out.print("Identificación: ");
        String id = scanner.nextLine().trim();

        if (existeIdentificacion(id)) {
            System.out.println("Error: Ya existe una persona con esa identificación.");
            return;
        }

        System.out.print("Correo: ");
        String correo = scanner.nextLine().trim();

        System.out.print("Curso inscrito: ");
        String curso = scanner.nextLine().trim();

        if (nombre.isEmpty() || id.isEmpty() || correo.isEmpty() || curso.isEmpty()) {
            System.out.println("Error: Todos los campos son obligatorios.");
            return;
        }

        personas.add(new Estudiante(nombre, id, correo, curso));
        System.out.println("Estudiante registrado correctamente.");
    }

    static void registrarInstructor() {
        System.out.println("\n--- Registrar Instructor ---");

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine().trim();

        System.out.print("Identificación: ");
        String id = scanner.nextLine().trim();

        if (existeIdentificacion(id)) {
            System.out.println("Error: Ya existe una persona con esa identificación.");
            return;
        }

        System.out.print("Correo: ");
        String correo = scanner.nextLine().trim();

        System.out.print("Especialidad: ");
        String especialidad = scanner.nextLine().trim();

        if (nombre.isEmpty() || id.isEmpty() || correo.isEmpty() || especialidad.isEmpty()) {
            System.out.println("Error: Todos los campos son obligatorios.");
            return;
        }

        personas.add(new Instructor(nombre, id, correo, especialidad));
        System.out.println("Instructor registrado correctamente.");
    }

    static void consultarPersona() {
        System.out.println("\n--- Consultar Persona ---");

        if (personas.isEmpty()) {
            System.out.println("No hay personas registradas.");
            return;
        }

        System.out.print("Ingrese la identificación a buscar: ");
        String id = scanner.nextLine().trim();

        for (Persona p : personas) {
            if (p.getIdentificacion().equals(id)) {
                p.mostrarInformacion();
                return;
            }
        }

        System.out.println("No se encontró ninguna persona con esa identificación.");
    }

    static void mostrarTodos() {
        System.out.println("\n--- Lista de personas registradas ---");

        if (personas.isEmpty()) {
            System.out.println("No hay personas registradas.");
            return;
        }

        for (Persona p : personas) {
            p.mostrarInformacion();
        }
    }

    static boolean existeIdentificacion(String id) {
        for (Persona p : personas) {
            if (p.getIdentificacion().equals(id)) {
                return true;
            }
        }
        return false;
    }

    static int leerEntero() {
        while (true) {
            try {
                int valor = Integer.parseInt(scanner.nextLine().trim());
                return valor;
            } catch (NumberFormatException e) {
                System.out.print("Por favor ingrese un número válido: ");
            }
        }
    }
}
