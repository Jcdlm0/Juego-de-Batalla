/*
 CC2008 – POO
 28/09/2025
 Autor: Julio César de León Molina
 Descripción: Juego de Batalla 
 Clase que representa al jugador, hereda de Combatiente
 Tiene la capacidad de usar items durante la batalla
 */
import java.util.ArrayList;
import java.util.List;

public class Jugador extends Combatiente {
    private String rol;
    private List<Item> items;
    
    public Jugador(String nombre, int puntosVida, int poderAtaque, String rol) {
        super(nombre, puntosVida, poderAtaque);
        this.rol = rol;
        this.items = new ArrayList<>();
        inicializarItems();
    }
    
    private void inicializarItems() {
        if ("Guerrero".equals(rol)) {
            items.add(new Item("Poción de Vida", "CURAR", 30));
            items.add(new Item("Poción de Fuerza", "ATAQUE", 15));
        } else if ("Explorador".equals(rol)) {
            items.add(new Item("Poción de Vida", "CURAR", 20));
            items.add(new Item("Poción de Vida Grande", "CURAR", 40));
            items.add(new Item("Poción de Fuerza", "ATAQUE", 10));
            items.add(new Item("Poción de Fuerza Grande", "ATAQUE", 20));
            items.add(new Item("Poción de Protección", "DEFENSA", 25));
        }
    }
    
    /**
     * Usa un item del inventario
     * @param itemIndex Índice del item a usar
     * @param objetivo Combatiente afectado por el item
     */
    public void usarItem(int itemIndex, Combatiente objetivo) {
        if (itemIndex >= 0 && itemIndex < items.size()) {
            Item item = items.get(itemIndex);
            item.usar(objetivo);
            items.remove(itemIndex);
        }
    }
    
    public List<Item> getItemsDisponibles() {
        return new ArrayList<>(items);
    }
    
    public String getRol() {
        return rol;
    }
    
    public int getCantidadItems() {
        return items.size();
    }
    
    @Override
    public void tomarTurno() {
        // La implementación específica estará en Batalla para interactuar con el usuario
        // Este método se mantiene abstracto en la práctica
    }
    
    @Override
    public String toString() {
        return super.toString() + " [Rol: " + rol + ", Items: " + items.size() + "]";
    }
}