/*
 CC2008 – POO
 28/09/2025
 Autor: Julio César de León Molina
 Descripción: Juego de Batalla 
 Clase que representa los items que puede usar el jugador
 */
public class Item {
    private String nombre;
    private String tipo;
    private int valor;
    
    public Item(String nombre, String tipo, int valor) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.valor = valor;
    }
    
    public String getNombre() { 
        return nombre; 
    }
    
    public String getTipo() { 
        return tipo; 
    }
    
    public int getValor() { 
        return valor; 
    }
    
    /**
     * Aplica el efecto del item al combatiente objetivo
     * @param objetivo Combatiente afectado por el item
     */
    public void usar(Combatiente objetivo) {
        String mensaje = "";
        
        switch (tipo) {
            case "CURAR":
                objetivo.setPuntosVida(objetivo.getPuntosVida() + valor);
                mensaje = "Curó " + valor + " puntos de vida a " + objetivo.getNombre();
                break;
            case "ATAQUE":
                objetivo.setPoderAtaque(objetivo.getPoderAtaque() + valor);
                mensaje = "Aumentó el ataque de " + objetivo.getNombre() + " en " + valor;
                break;
            case "DEFENSA":
                // En una implementación más completa, esto podría reducir el daño recibido
                mensaje = "Aplicó defensa a " + objetivo.getNombre();
                break;
            default:
                mensaje = "Usó " + nombre + " en " + objetivo.getNombre();
        }
        
        Main.mostrarMensaje(mensaje + "!");
    }
    
    @Override
    public String toString() {
        return nombre + " (" + tipo + ": " + valor + ")";
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Item item = (Item) obj;
        return nombre.equals(item.nombre) && tipo.equals(item.tipo);
    }
}