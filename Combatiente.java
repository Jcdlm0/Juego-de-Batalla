/*
 CC2008 – POO
 28/09/2025
 Autor: Julio César de León Molina
 Descripción: Juego de Batalla 
 Clase base abstracta para todos los combatientes en la batalla
 Implementa la funcionalidad común para jugadores y enemigos
 */
import java.util.ArrayList;
import java.util.List;

public abstract class Combatiente {
    private String nombre;
    private int puntosVida;
    private int poderAtaque;
    
    public Combatiente(String nombre, int puntosVida, int poderAtaque) {
        this.nombre = nombre;
        this.puntosVida = puntosVida;
        this.poderAtaque = poderAtaque;
    }
    
    // Getters y Setters
    public String getNombre() { 
        return nombre; 
    }
    
    public int getPuntosVida() { 
        return puntosVida; 
    }
    
    public int getPoderAtaque() { 
        return poderAtaque; 
    }
    
    public void setPuntosVida(int vida) { 
        this.puntosVida = vida; 
    }
    
    public void setPoderAtaque(int ataque) {
        this.poderAtaque = ataque;
    }
    
    /**
     * Método para atacar a otro combatiente
     * @param objetivo El combatiente que recibe el ataque
     */
    public void atacar(Combatiente objetivo) {
        if (objetivo.estaVivo()) {
            int danio = this.poderAtaque;
            objetivo.recibirDanio(danio);
        }
    }
    
    /**
     * Método para recibir daño en batalla
     * @param danio Cantidad de daño a recibir
     */
    public void recibirDanio(int danio) {
        this.puntosVida -= danio;
        if (this.puntosVida < 0) {
            this.puntosVida = 0;
        }
    }
    
    /**
     * Método abstracto que cada subclase debe implementar
     */
    public abstract void tomarTurno();
    
    /**
     * Verifica si el combatiente está vivo
     * @return true si tiene puntos de vida mayor a 0
     */
    public boolean estaVivo() {
        return puntosVida > 0;
    }
    
    @Override
    public String toString() {
        return nombre + " (Vida: " + puntosVida + ", Ataque: " + poderAtaque + ")";
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Combatiente that = (Combatiente) obj;
        return nombre.equals(that.nombre);
    }
}