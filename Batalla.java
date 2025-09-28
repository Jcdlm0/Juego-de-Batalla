/*
 CC2008 – POO
 28/09/2025
 Autor: Julio César de León Molina
 Descripción: Juego de Batalla 
 Clase que gestiona la batalla entre el jugador y los enemigos
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Batalla {
    private Jugador jugador;
    private List<Enemigo> enemigos;
    private List<String> historialAcciones;
    private int turno;
    
    public Batalla(Jugador jugador) {
        this.jugador = jugador;
        this.enemigos = new ArrayList<>();
        this.historialAcciones = new ArrayList<>();
        this.turno = 1;
    }
    
    public void agregarEnemigo(Enemigo enemigo) {
        enemigos.add(enemigo);
    }
    
    public void iniciarBatalla() {
        Main.mostrarMensaje("\n=== COMIENZA LA BATALLA ===");
        Main.mostrarMensaje("Enemigos en la batalla: " + enemigos.size());
        
        boolean batallaActiva = true;
        
        while (batallaActiva && jugador.estaVivo() && hayEnemigosVivos()) {
            Main.mostrarMensaje("\n--- Turno " + turno + " ---");
            mostrarEstado();
            
            // Turno del jugador
            turnoJugador();
            if (!hayEnemigosVivos()) {
                batallaActiva = false;
                continue;
            }
            
            // Turno de los enemigos
            turnoEnemigos();
            
            turno++;
            
            // Pequeña pausa entre turnos para mejor legibilidad
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        
        mostrarResultadoFinal();
    }
    
    private void turnoJugador() {
        Main.mostrarMensaje("\n--- Turno de " + jugador.getNombre() + " ---");
        boolean accionCompletada = false;
        
        while (!accionCompletada) {
            Main.mostrarMensaje("Opciones:");
            Main.mostrarMensaje("1. Atacar");
            Main.mostrarMensaje("2. Usar item");
            Main.mostrarMensaje("3. Pasar turno");
            Main.mostrarMensaje("Seleccione una opción: ");
            
            int opcion = Main.leerEntero();
            
            switch (opcion) {
                case 1:
                    atacarJugador();
                    accionCompletada = true;
                    break;
                case 2:
                    usarItemJugador();
                    accionCompletada = true;
                    break;
                case 3:
                    agregarAccionHistorial(jugador.getNombre() + " pasó su turno");
                    Main.mostrarMensaje(jugador.getNombre() + " pasó el turno.");
                    accionCompletada = true;
                    break;
                default:
                    Main.mostrarMensaje("Opción inválida. Intente nuevamente.");
            }
        }
    }
    
    private void atacarJugador() {
        Main.mostrarMensaje("Seleccione el enemigo a atacar:");
        List<Enemigo> enemigosVivos = new ArrayList<>();
        int index = 1;
        
        for (Enemigo enemigo : enemigos) {
            if (enemigo.estaVivo()) {
                Main.mostrarMensaje(index + ". " + enemigo);
                enemigosVivos.add(enemigo);
                index++;
            }
        }
        
        if (enemigosVivos.isEmpty()) {
            Main.mostrarMensaje("No hay enemigos vivos para atacar.");
            return;
        }
        
        int seleccion = Main.leerEntero() - 1;
        if (seleccion >= 0 && seleccion < enemigosVivos.size()) {
            Enemigo objetivo = enemigosVivos.get(seleccion);
            int vidaAntes = objetivo.getPuntosVida();
            jugador.atacar(objetivo);
            int danio = vidaAntes - objetivo.getPuntosVida();
            
            String accion = jugador.getNombre() + " atacó a " + objetivo.getNombre() + 
                           " (-" + danio + " vida)";
            agregarAccionHistorial(accion);
            Main.mostrarMensaje(accion);
            
            if (!objetivo.estaVivo()) {
                Main.mostrarMensaje("¡" + objetivo.getNombre() + " ha sido derrotado!");
            }
        } else {
            Main.mostrarMensaje("Selección inválida.");
        }
    }
    
    private void usarItemJugador() {
        List<Item> items = jugador.getItemsDisponibles();
        if (items.isEmpty()) {
            Main.mostrarMensaje("No tienes items disponibles.");
            return;
        }
        
        Main.mostrarMensaje("Items disponibles:");
        for (int i = 0; i < items.size(); i++) {
            Main.mostrarMensaje((i + 1) + ". " + items.get(i));
        }
        
        Main.mostrarMensaje("Seleccione un item: ");
        int itemIndex = Main.leerEntero() - 1;
        
        if (itemIndex >= 0 && itemIndex < items.size()) {
            // Para simplificar, el item se usa en el jugador mismo
            Item item = items.get(itemIndex);
            jugador.usarItem(itemIndex, jugador);
            String accion = jugador.getNombre() + " usó " + item.getNombre();
            agregarAccionHistorial(accion);
        } else {
            Main.mostrarMensaje("Selección inválida.");
        }
    }
    
    private void turnoEnemigos() {
        for (Enemigo enemigo : enemigos) {
            if (enemigo.estaVivo() && jugador.estaVivo()) {
                Main.mostrarMensaje("\n--- Turno de " + enemigo.getNombre() + " ---");
                
                // IA simple: 70% de probabilidad de atacar, 30% de usar habilidad
                Random random = new Random();
                if (random.nextDouble() < 0.7) {
                    // Atacar al jugador
                    int vidaAntes = jugador.getPuntosVida();
                    enemigo.atacar(jugador);
                    int danio = vidaAntes - jugador.getPuntosVida();
                    String accion = enemigo.getNombre() + " atacó a " + jugador.getNombre() + 
                                   " (-" + danio + " vida)";
                    agregarAccionHistorial(accion);
                    Main.mostrarMensaje(accion);
                } else {
                    // Usar habilidad especial
                    enemigo.usarHabilidadEspecial(jugador);
                    String accion = enemigo.getNombre() + " usó habilidad especial";
                    agregarAccionHistorial(accion);
                }
                
                if (!jugador.estaVivo()) {
                    break;
                }
            }
        }
    }
    
    private boolean hayEnemigosVivos() {
        for (Enemigo enemigo : enemigos) {
            if (enemigo.estaVivo()) {
                return true;
            }
        }
        return false;
    }
    
    private void mostrarEstado() {
        Main.mostrarMensaje("\n--- ESTADO ACTUAL ---");
        Main.mostrarMensaje("JUGADOR:");
        Main.mostrarMensaje("  " + jugador.toString());
        
        Main.mostrarMensaje("ENEMIGOS:");
        for (Enemigo enemigo : enemigos) {
            if (enemigo.estaVivo()) {
                Main.mostrarMensaje("  " + enemigo.toString());
            } else {
                Main.mostrarMensaje("  " + enemigo.getNombre() + " (DERROTADO)");
            }
        }
        
        Main.mostrarMensaje("\n--- ÚLTIMAS ACCIONES ---");
        int inicio = Math.max(0, historialAcciones.size() - 3);
        for (int i = inicio; i < historialAcciones.size(); i++) {
            Main.mostrarMensaje("- " + historialAcciones.get(i));
        }
    }
    
    private void mostrarResultadoFinal() {
        Main.mostrarMensaje("\n=== FIN DE LA BATALLA ===");
        
        if (jugador.estaVivo()) {
            Main.mostrarMensaje("¡VICTORIA! " + jugador.getNombre() + " ha ganado la batalla!");
        } else {
            Main.mostrarMensaje("DERROTA... " + jugador.getNombre() + " ha sido derrotado.");
        }
        
        mostrarEstado();
    }
    
    private void agregarAccionHistorial(String accion) {
        historialAcciones.add("Turno " + turno + ": " + accion);
        // Mantener solo las últimas 10 acciones
        if (historialAcciones.size() > 10) {
            historialAcciones.remove(0);
        }
    }
}