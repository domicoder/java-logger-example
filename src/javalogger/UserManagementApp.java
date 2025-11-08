
package javalogger;

import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

class UsuarioNoEncontradoException extends Exception {

    public UsuarioNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}

class Usuario {

    private String username;
    private String nombreCompleto;

    public Usuario(String username, String nombreCompleto) {
        this.username = username;
        this.nombreCompleto = nombreCompleto;
    }

    public String getUsername() {
        return username;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    @Override
    public String toString() {
        return "Usuario{"
                + "username='" + username + '\''
                + ", nombreCompleto='" + nombreCompleto + '\''
                + '}';
    }
}

class UserService {

    private static final Logger logger = Logger.getLogger(UserService.class.getName());
    private final Map<String, Usuario> usuarios = new HashMap<>();

    public UserService() {
        agregarUsuario(new Usuario("admin", "Administrador General"));
        agregarUsuario(new Usuario("jsanchez", "Juan Sanchez"));
        agregarUsuario(new Usuario("mperez", "Maria Perez"));
    }

    public void agregarUsuario(Usuario usuario) {
        usuarios.put(usuario.getUsername(), usuario);
    }

    public Usuario buscarUsuario(String username) throws UsuarioNoEncontradoException {
        if (!usuarios.containsKey(username)) {
            logger.log(Level.WARNING, "Búsqueda fallida. Usuario no encontrado: {0}", username);
            throw new UsuarioNoEncontradoException("No se encontró el usuario con username: " + username);
        }
        return usuarios.get(username);
    }
}

/**
 *
 * @author sanchezyander
 */
public class UserManagementApp {

    public static void main(String[] args) {
        UserService userService = new UserService();

        probarBusqueda(userService, "admin");      // Existe
        probarBusqueda(userService, "jsanchez");   // Existe
        probarBusqueda(userService, "desconocido"); // No existe
        probarBusqueda(userService, "otro");        // No existe
    }

    private static void probarBusqueda(UserService userService, String username) {
        try {
            Usuario usuario = userService.buscarUsuario(username);
            System.out.println("Usuario encontrado: " + usuario);
        } catch (UsuarioNoEncontradoException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}
