package javalogger;

import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

class AutenticacionFallidaException extends Exception {

    public AutenticacionFallidaException(String mensaje) {
        super(mensaje);
    }
}

class AuthService {

    private static final Logger logger = Logger.getLogger(AuthService.class.getName());
    private final Map<String, String> usuarios = new HashMap<>();

    public AuthService() {
        usuarios.put("admin", "1234");
        usuarios.put("user", "abcd");
    }

    public void autenticar(String username, String password) throws AutenticacionFallidaException {
        if (!usuarios.containsKey(username) || !usuarios.get(username).equals(password)) {
            logger.log(Level.WARNING, "Intento de login fallido para el usuario: {0}", username);
            throw new AutenticacionFallidaException("Credenciales incorrectas para el usuario: " + username);
        }
    }
}

/**
 *
 * @author sanchezyander
 */
public class AuthApp {

    public static void main(String[] args) {
        AuthService authService = new AuthService();

        // Pruebas de autenticación
        probarLogin(authService, "admin", "1234"); // Correcto
        probarLogin(authService, "admin", "0000"); // Fallido
        probarLogin(authService, "user", "abcd");  // Correcto
        probarLogin(authService, "otro", "xyz");   // Fallido
    }

    private static void probarLogin(AuthService authService, String username, String password) {
        try {
            authService.autenticar(username, password);
            System.out.println("Login exitoso para: " + username);
        } catch (AutenticacionFallidaException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}
