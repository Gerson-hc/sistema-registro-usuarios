import java.util.ArrayList;
import java.util.Scanner;

/**
 * Sistema de Registro de Usuarios
 * Autor: Gerson Herreño
 * Descripción: Sistema de consola para registrar y consultar usuarios,
 * aplicando programación orientada a objetos (clase Usuario) y
 * estructuras de datos (ArrayList<Usuario>).
 */
public class Main {

    // Lista para almacenar los usuarios registrados
    static ArrayList<Usuario> usuarios = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        System.out.println("=== SISTEMA DE REGISTRO DE USUARIOS ===");

        do {
            mostrarMenu();
            opcion = leerOpcion();

            switch (opcion) {
                case 1: registrarUsuario(); break;
                case 2: listarUsuarios(); break;
                case 3: buscarUsuario(); break;
                case 0: System.out.println("Saliendo del sistema..."); break;
                default: System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        scanner.close();
    }

    static void mostrarMenu() {
        System.out.println("\n--- MENU PRINCIPAL ---");
        System.out.println("1. Registrar usuario");
        System.out.println("2. Listar usuarios");
        System.out.println("3. Buscar usuario");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");
    }

    // Lee la opción del menú de forma segura: si se ingresa texto en vez de
    // un número, no se cae con excepción, simplemente cae en "Opción no válida".
    static int leerOpcion() {
        String entrada = scanner.nextLine();
        try {
            return Integer.parseInt(entrada.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    static void registrarUsuario() {
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Correo: ");
        String correo = scanner.nextLine();

        if (!correo.contains("@")) {
            System.out.println("Error: correo inválido.");
            return;
        }

        if (correoYaRegistrado(correo)) {
            System.out.println("Error: ya existe un usuario registrado con ese correo.");
            return;
        }

        System.out.print("Contraseña (mín. 6 caracteres): ");
        String contrasena = scanner.nextLine();

        if (contrasena.length() < 6) {
            System.out.println("Error: la contraseña debe tener al menos 6 caracteres.");
            return;
        }

        // Nota: en un entorno real la contraseña se guardaría con hash (ej. BCrypt),
        // nunca en texto plano. Se deja así por ser un ejercicio de consola.
        usuarios.add(new Usuario(nombre, correo, contrasena));
        System.out.println("Usuario registrado exitosamente.");
    }

    static boolean correoYaRegistrado(String correo) {
        for (Usuario u : usuarios) {
            if (u.getCorreo().equalsIgnoreCase(correo)) {
                return true;
            }
        }
        return false;
    }

    static void listarUsuarios() {
        if (usuarios.isEmpty()) {
            System.out.println("No hay usuarios registrados.");
            return;
        }
        System.out.println("\n--- USUARIOS REGISTRADOS ---");
        for (int i = 0; i < usuarios.size(); i++) {
            System.out.println((i + 1) + ". " + usuarios.get(i));
        }
    }

    static void buscarUsuario() {
        System.out.print("Ingrese el correo a buscar: ");
        String correo = scanner.nextLine();
        for (Usuario u : usuarios) {
            if (u.getCorreo().equalsIgnoreCase(correo)) {
                System.out.println("Usuario encontrado: " + u.getNombre());
                return;
            }
        }
        System.out.println("Usuario no encontrado.");
    }
}

/**
 * Representa a un usuario del sistema.
 * Encapsula sus datos (nombre, correo, contraseña) mediante atributos
 * privados y expone el acceso a través de getters — esto es lo que
 * convierte el registro de usuarios en POO real, en vez de guardar
 * cada usuario como un arreglo de texto suelto.
 */
class Usuario {
    private String nombre;
    private String correo;
    private String contrasena;

    public Usuario(String nombre, String correo, String contrasena) {
        this.nombre = nombre;
        this.correo = correo;
        this.contrasena = contrasena;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public String getContrasena() {
        return contrasena;
    }

    @Override
    public String toString() {
        return nombre + " | " + correo;
    }
}
