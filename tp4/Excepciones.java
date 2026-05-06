package tp4;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Excepciones {

    public static void main(String[] args) {
        ejercicio1_1();
        ejercicio1_2();
        ejercicio1_3();

        try {
            ejercicio2_1();
        } catch (IllegalArgumentException e) {
            System.out.println("Error de validación: " + e.getMessage());
        }

        ejercicio2_2();
        ejercicio3_1();
        ejercicio3_2();
        ejercicio4_1();
    }

    // ── Sección 1 ────

    public static void ejercicio1_1() {
        System.out.println("-- Ejercicio 1.1 --");
        try {
            int numero = Integer.parseInt("abc");
        } catch (NumberFormatException e) {
            System.out.println("Mensaje : " + e.getMessage());
            System.out.println("Tipo    : " + e.getClass().getName());
        }
    }

    public static void ejercicio1_2() {
        System.out.println("-- Ejercicio 1.2 --");
        try {
            int resultado = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Error aritmético: " + e.getMessage());
        } finally {
            System.out.println("Limpieza final");
        }
    }

    public static void ejercicio1_3() {
        System.out.println("-- Ejercicio 1.3 --");
        calcular("abc");
        calcular("0");
        calcular("5");
    }

    static void calcular(String input) {
        try {
            int numero = Integer.parseInt(input);
            int resultado = 100 / numero;
            System.out.println("Resultado: " + resultado);
        } catch (NumberFormatException | ArithmeticException e) {
            System.out.println("Error de cálculo o conversión");
        }
    }

    // ── Sección 2 ──────

    static void registrarUsuario(String nombre, int edad) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede ser nulo o estar en blanco.");
        }
        if (edad < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa.");
        }
        System.out.println("Usuario registrado: " + nombre + ", edad: " + edad);
    }

    public static void ejercicio2_1() {
        System.out.println("-- Ejercicio 2.1 --");
        registrarUsuario("", 25);
    }

    public static void ejercicio2_2() {
        System.out.println("-- Ejercicio 2.2 --");
        try {
            registrarUsuario("Juan", -5);
        } catch (IllegalArgumentException e) {
            System.out.println("Error de validación: " + e.getMessage());
        }
        try {
            registrarUsuario("María", 30);
        } catch (IllegalArgumentException e) {
            System.out.println("Error de validación: " + e.getMessage());
        }
    }

    // ── Sección 3 ──────

    public static void ejercicio3_1() {
        System.out.println("-- Ejercicio 3.1 --");
        CuentaBancaria cuenta = new CuentaBancaria(500.0);
        try {
            cuenta.retirar(200.0);
            cuenta.retirar(400.0);
        } catch (SaldoInsuficienteException e) {
            System.out.println("Error bancario: " + e.getMessage());
        }
    }

    public static void ejercicio3_2() {
        System.out.println("-- Ejercicio 3.2 --");
        try {
            Producto p = new Producto("Camisa", -100.0);
        } catch (ProductoInvalidoException e) {
            System.out.println("Producto inválido: " + e.getMessage());
        }
    }

    // ── Sección 4 ───────

    public static void ejercicio4_1() {
        System.out.println("-- Ejercicio 4.1 --");
        try (BufferedReader br = new BufferedReader(new FileReader("personas.txt"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }
}

// ── Clases auxiliares ───────

class SaldoInsuficienteException extends Exception {
    public SaldoInsuficienteException(String mensaje) {
        super(mensaje);
    }
}





