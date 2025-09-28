/*
 CC2008 – POO
 28/09/2025
 Autor: Julio César de León Molina
 Descripción: Juego de Batalla 
 Clase principal que actúa como controlador del programa
 Implementa la lógica principal y la interacción con el usuario
 */
import java.util.Scanner;
import java.util.Random;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static Random random = new Random();
    
    public static void main(String[] args) {
        mostrarMensaje("=== SIMULADOR DE BATALLA POR TURNOS ===");
        mostrarMensaje("Bienvenido al sistema de batalla RPG\n");
        
        // Crear jugador
        Jugador jugador = crearJugador();
        
        // Crear batalla
        Batalla batalla = new Batalla(jugador);
        
        // Agregar enemigos aleatorios (1-3 enemigos)
        int cantidadEnemigos = random.nextInt(3) + 1;
        mostrarMensaje("\nGenerando " + cantidadEnemigos + " enemigos...");
        
        for (int i = 0; i < cantidadEnemigos; i++) {
            batalla.agregarEnemigo(crearEnemigoAleatorio(i + 1));
        }
        
        // Iniciar batalla
        batalla.iniciarBatalla();
        
        scanner.close();
    }
    
    private static Jugador crearJugador() {
        mostrarMensaje("=== CREACIÓN DEL JUGADOR ===");
        mostrarMensaje("Ingrese el nombre del jugador: ");
        String nombre = scanner.nextLine();
        
        if (nombre.trim().isEmpty()) {
            nombre = "Héroe";
        }
        
        String rol = "";
        boolean rolValido = false;
        
        while (!rolValido) {
            mostrarMensaje("\nSeleccione el rol:");
            mostrarMensaje("1. Guerrero (mucha vida, pocos items)");
            mostrarMensaje("2. Explorador (vida normal, muchos items)");
            mostrarMensaje("Opción: ");
            
            String opcion = scanner.nextLine();
            switch (opcion) {
                case "1":
                    rol = "Guerrero";
                    rolValido = true;
                    break;
                case "2":
                    rol = "Explorador";
                    rolValido = true;
                    break;
                default:
                    mostrarMensaje("Opción inválida. Intente nuevamente.");
            }
        }
        
        // Configurar estadísticas según el rol
        int vida = rol.equals("Guerrero") ? 150 : 100;
        int ataque = rol.equals("Guerrero") ? 25 : 20;
        
        Jugador jugador = new Jugador(nombre, vida, ataque, rol);
        mostrarMensaje("\n¡Jugador creado exitosamente!");
        mostrarMensaje(jugador.toString());
        
        return jugador;
    }
    
    private static Enemigo crearEnemigoAleatorio(int numero) {
        String[] tipos = {"Mago", "Curandero", "Arquero"};
        String tipo = tipos[random.nextInt(tipos.length)];
        boolean esJefe = random.nextDouble() < 0.3; // 30% de probabilidad de ser jefe
        
        String nombre = tipo + " " + numero + (esJefe ? " (Jefe)" : "");
        int vidaBase = 80;
        int ataqueBase = 15;
        
        Enemigo enemigo = new Enemigo(nombre, vidaBase, ataqueBase, tipo, esJefe);
        mostrarMensaje("  - " + enemigo.toString());
        
        return enemigo;
    }
    
    // Métodos estáticos para interacción con el usuario
    public static void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
    
    public static String leerEntrada() {
        return scanner.nextLine();
    }
    
    public static int leerEntero() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                mostrarMensaje("Por favor, ingrese un número válido: ");
            }
        }
    }
}