import java.util.Random;
import java.util.Scanner;
/**
 * Generador de contraseñas
 * 
 * @author Diego Gallardo
 * @version 1.0
 */
public class GeneradorContraseñas {
    
    private static final Random random = new Random();
    private static final String MINUSCULAS = "abcdefghijklmnopqrstuvwxyz";
    private static final String MAYUSCULAS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String NUMEROS = "0123456789";
    private static final String SIMBOLOS = "!@#$%^&*()_+-=[]{}|;:,.<>?";
    
    public static String generarSimple() {
        return generarAleatoria(8, MINUSCULAS + NUMEROS);
    }
    
    public static String generarSegura() {
        return generarAleatoria(12, MAYUSCULAS + MINUSCULAS + NUMEROS + SIMBOLOS);
    }
    
    public static String validarFuerza(String contrasena) {
        if (contrasena == null || contrasena.length() < 8) return "Débil";
        boolean mayus = false, minus = false, num = false, sim = false;
        for (char c : contrasena.toCharArray()) {
            if (Character.isUpperCase(c)) mayus = true;
            else if (Character.isLowerCase(c)) minus = true;
            else if (Character.isDigit(c)) num = true;
            else if (SIMBOLOS.indexOf(c) != -1) sim = true;
        }
        int count = (mayus ? 1 : 0) + (minus ? 1 : 0) + (num ? 1 : 0) + (sim ? 1 : 0);
        if (count >= 4) return "Fuerte";
        if (count >= 3) return "Media";
        return "Débil";
    }
    
    public static String generarConReglas(int longitud, boolean mayus, boolean minus, boolean numeros, boolean simbolos) {
        if (longitud < 4) longitud = 4;
        String pool = "";
        if (mayus) pool += MAYUSCULAS;
        if (minus) pool += MINUSCULAS;
        if (numeros) pool += NUMEROS;
        if (simbolos) pool += SIMBOLOS;
        if (pool.isEmpty()) {
            throw new IllegalArgumentException("Debe seleccionar al menos un tipo de carácter.");
        }
        return generarAleatoria(longitud, pool);
    }
    
    public static String generarAleatoria(int len, String pool) {
        if (pool.isEmpty()) {
            throw new IllegalArgumentException("El pool de caracteres no puede estar vacío.");
        }
        StringBuilder sb = new StringBuilder(len);
        for (int i = 0; i < len; i++) {
            sb.append(pool.charAt(random.nextInt(pool.length())));
        }
        return sb.toString();
    }
    
    public static int longitudRecomendada(String fuerza) {
        return switch (fuerza.toLowerCase()) {
            case "débil" -> 8;
            case "media" -> 10;
            case "fuerte" -> 12;
            default -> throw new IllegalArgumentException("Fuerza inválida: " + fuerza);
        };
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;
        do {
            System.out.println("\n1. Simple\n2. Segura\n3. Validar\n4. Personalizada\n5. Longitud recomendada\n6. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();
            
            switch (opcion) {
                case 1 -> System.out.println("Simple: " + generarSimple());
                case 2 -> System.out.println("Segura: " + generarSegura());
                case 3 -> {
                    System.out.print("Contraseña: ");
                    String pass = sc.nextLine();
                    System.out.println("Fuerza: " + validarFuerza(pass));
                }
                case 4 -> {
                    System.out.print("Longitud: ");
                    int len = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Mayús (s/n): ");
                    boolean m = sc.nextLine().toLowerCase().startsWith("s");
                    System.out.print("Minús (s/n): ");
                    boolean n = sc.nextLine().toLowerCase().startsWith("s");
                    System.out.print("Números (s/n): ");
                    boolean nu = sc.nextLine().toLowerCase().startsWith("s");
                    System.out.print("Símbolos (s/n): ");
                    boolean s = sc.nextLine().toLowerCase().startsWith("s");
                    try {
                        System.out.println("Personalizada: " + generarConReglas(len, m, n, nu, s));
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
                case 5 -> {
                    System.out.print("Fuerza (débil/media/fuerte): ");
                    String f = sc.nextLine();
                    try {
                        System.out.println("Longitud recomendada: " + longitudRecomendada(f));
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
                case 6 -> System.out.println("Adiós!");
                default -> System.out.println("Inválida.");
            }
        } while (opcion != 6);
        sc.close();
    }
}