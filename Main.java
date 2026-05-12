import java.util.Scanner;
import java.util.ArrayList;

/**
 * Sistema de Registro de Usuarios
 * Autor: Gerson Herreño
 * Descripción: Sistema básico para registrar y consultar usuarios
 */
public class Main {

    // Lista para almacenar usuarios registrados
    static ArrayList<String[]> usuarios = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        System.out.println("=== SISTEMA DE REGISTRO DE USUARIOS ===");

        do {
            mostrarMenu();
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1: registrarUsuario(); break;
                case 2: listarUsuarios(); break;
                case 3: buscarUsuario(); break;
                case 0: System.out.println("Saliendo del sistema..."); break;
                default: System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);
    }

    static void mostrarMenu() {
        System.out.println("\n--- MENU PRINCIPAL ---");
        System.out.println("1. Registrar usuario");
        System.out.println("2. Listar usuarios");
        System.out.println("3. Buscar usuario");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opcion: ");
    }

    static void registrarUsuario() {
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Correo: ");
        String correo = scanner.nextLine();

        // Validacion de correo
        if (!correo.contains("@")) {
            System.out.println("Error: correo invalido.");
            return;
        }

        System.out.print("Contrasena (min 6 caracteres): ");
        String contrasena = scanner.nextLine();

        // Validacion de contrasena
        if (contrasena.length() < 6) {
            System.out.println("Error: la contrasena debe tener al menos 6 caracteres.");
            return;
        }

        usuarios.add(new String[]{nombre, correo, contrasena});
        System.out.println("Usuario registrado exitosamente.");
    }

    static void listarUsuarios() {
        if (usuarios.isEmpty()) {
            System.out.println("No hay usuarios registrados.");
            return;
        }
        System.out.println("\n--- USUARIOS REGISTRADOS ---");
        for (int i = 0; i < usuarios.size(); i++) {
            System.out.println((i+1) + ". " + usuarios.get(i)[0] + " | " + usuarios.get(i)[1]);
        }
    }

    static void buscarUsuario() {
        System.out.print("Ingrese el correo a buscar: ");
        String correo = scanner.nextLine();
        for (String[] u : usuarios) {
            if (u[1].equalsIgnoreCase(correo)) {
                System.out.println("Usuario encontrado: " + u[0]);
                return;
            }
        }
        System.out.println("Usuario no encontrado.");
    }
}