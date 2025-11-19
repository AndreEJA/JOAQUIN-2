package services;

import entities.Usuario;

import java.util.*;

public class ServiceUsuario {
    // Mapa para almacenar los usuarios por su ID
    Map<Integer, Usuario> usuarios = new HashMap<>();

    public void agregarUsuario(Usuario usuario) {
        // Revisar que el usuario no este
        if (usuarios.containsKey(usuario.getId())) {
            System.out.println("Error: Ya existe un usuario con el ID " + usuario.getId());
            return;
        }
        // Agregamos el usuario al mapa usando su ID como clave
        usuarios.put(usuario.getId(), usuario);
    }

    public Usuario obtenerUsuario(int id) {
        // Obtenemos el usuario por su ID
        return usuarios.get(id);
    }

    public void ListarUsuarios() {
        // Listamos usuarios en orden alfabetico
        List<Usuario> listaUsuarios = new ArrayList<>(usuarios.values());
        // Ordenamos la lista por nombre
        listaUsuarios.sort(Comparator.comparing(Usuario::getNombre));
        // Imprimimos la lista
        for (Usuario usuario : listaUsuarios) {
            // Metodo tostring
            System.out.println(usuario);
        }
    }

    public void UsuariosPorTipo() {
        // Obtenemos la cantidad de usuarios por tipo
        Map<String, Integer> conteoPorTipo = new HashMap<>();
        // Recorremos los usuarios y contamos por tipo
        for (Usuario usuario : usuarios.values()) {
            // Obtener el nombre de la clase del usuario
            String tipo = usuario.getClass().getSimpleName();
            // Incrementar el conteo para este tipo
            conteoPorTipo.put(tipo, conteoPorTipo.getOrDefault(tipo, 0) + 1);
        }
        // Imprimimos el conteo por tipo
        for (Map.Entry<String, Integer> entry : conteoPorTipo.entrySet()) {
            System.out.println("Tipo: " + entry.getKey() + ", Cantidad: " + entry.getValue());
        }
    }
}
