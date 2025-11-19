package run;

import services.ServiceUsuario;

import java.util.*;

public class Main {
    public static int safeInt(Scanner sc, String prompt) {
        // Loop infinito hasta que el input sea valido
        while(true) {
            try {
                // Imprimimos el prompt
                System.out.print(prompt);
                // Parseamos a integer, el try catch sirve de safety net
                return Integer.parseInt(sc.nextLine());
            } catch(Exception err) {
                // Mostramos el error en caso de error
                System.out.printf("Hubo un error! %s\n", err);
            }
        }
    }

    public static void main(String[] args) {
        ServiceUsuario service = new ServiceUsuario();
        // Todas las funciones de usuario con User Input
        Scanner scanner = new Scanner(System.in);
        // Loop infinito hasta que el usuario decida salir
        while (true) {
            // Obtenemos la opcion del usuario
            System.out.println("Seleccione una opcion:");
            System.out.println("1. Listar Usuarios");
            System.out.println("2. Contar Usuarios por Tipo");
            System.out.println("3. Agregar Usuario");
            System.out.println("4. Salir");
            int opcion = safeInt(scanner, "Opcion: ");

            // Switch case para las opciones
            switch (opcion) {
                case 1:
                    // Listar Usuarios
                    service.ListarUsuarios();
                    break;
                case 2:
                    // Contar Usuarios por Tipo
                    service.UsuariosPorTipo();
                    break;
                case 3:
                    // Agregar Usuario
                    System.out.println("Seleccione el tipo de usuario a agregar:");
                    System.out.println("1. Lector");
                    System.out.println("2. Editor");
                    System.out.println("3. Administrador");
                    int tipoUsuario = safeInt(scanner, "Tipo de Usuario: ");

                    // Datos comunes
                    System.out.print("ID: ");
                    int id = safeInt(scanner, "");
                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Email: ");
                    String email = scanner.nextLine();

                    // Datos especificos por tipo
                    if (tipoUsuario == 1) {
                        // Lector
                        entities.Lector lector = new entities.Lector();
                        lector.setId(id);
                        lector.setNombre(nombre);
                        lector.setEmail(email);
                        System.out.print("Temas Favoritos (separados por comas): ");
                        String temasInput = scanner.nextLine();
                        Set<String> temasFavoritos = new HashSet<>(Arrays.asList(temasInput.split(",")));
                        lector.setTemasFavoritos(temasFavoritos);
                        service.agregarUsuario(lector);
                    } else if (tipoUsuario == 2) {
                        // Editor
                        entities.Editor editor = new entities.Editor();
                        editor.setId(id);
                        editor.setNombre(nombre);
                        editor.setEmail(email);
                        System.out.print("Secciones Asignadas (separadas por comas): ");
                        String seccionesInput = scanner.nextLine();
                        List<String> seccionesAsignadas = Arrays.asList(seccionesInput.split(","));
                        editor.setSeccionesAsignadas(seccionesAsignadas);
                        service.agregarUsuario(editor);
                    } else if(tipoUsuario == 3) {
                        // Admin
                        entities.Administrador admin = new entities.Administrador();
                        admin.setId(id);
                        admin.setNombre(nombre);
                        admin.setEmail(email);
                        System.out.print("Nivel de Acceso (1-5): ");
                        int nivelAcceso = safeInt(scanner, "");
                        admin.setNivelDeAcceso(nivelAcceso);
                        service.agregarUsuario(admin);
                    } else {
                        System.out.println("Tipo de usuario invalido.");
                    }
                    break;
                case 4:
                    // Salir
                    System.out.println("Saliendo...");
                    scanner.close();
                    return;
                default:
                    // Opcion invalida
                    System.out.println("Opcion invalida. Intente de nuevo.");
            }
        }
    }
}