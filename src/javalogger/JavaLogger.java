package javalogger;

import java.util.Scanner;

/**
 *
 * @author sanchezyander
 */
public class JavaLogger {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Elige una opción: ");
        System.out.println("0 - Salir");
        System.out.println("1 - App Autenticación de Usuarios");
        System.out.println("2 - App Sistema de Gestión de Usuarios");

        try {
            int choice = in.nextInt();

            switch (choice) {
                case 1 -> AuthApp.main(args);
                case 2 -> UserManagementApp.main(args);
                default -> throw new AssertionError();
            }

        } catch (Exception e) {
            System.out.println("Entrada inválida. Debes escribir un número.");
        }
    }
}
