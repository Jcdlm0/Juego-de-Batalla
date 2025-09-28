/*
 CC2008 – POO
 28/09/2025
 Autor: Julio César de León Molina
 Descripción: Juego de Batalla 
 Clase que representa a los enemigos, hereda de Combatiente
 Tiene habilidades especiales según su tipo
 */
import java.util.Random;

public class Enemigo extends Combatiente {
    private String tipo;
    private boolean esJefe;
    private Random random;
    
    public Enemigo(String nombre, int puntosVida, int poderAtaque, String tipo, boolean esJefe) {
        super(nombre, puntosVida + (esJefe ? 50 : 0), poderAtaque + (esJefe ? 10 : 0));
        this.tipo = tipo;
        this.esJefe = esJefe;
        this.random = new Random();
    }
    
    public String getTipo() { 
        return tipo; 
    }
    
    public boolean esJefe() { 
        return esJefe; 
    }
    
    /**
     * Usa la habilidad especial según el tipo de enemigo
     * @param objetivo Combatiente afectado por la habilidad
     */
    public void usarHabilidadEspecial(Combatiente objetivo) {
        int efecto = esJefe ? 2 : 1; // Los jefes tienen efectos duplicados
        String mensaje = "";
        
        switch (tipo) {
            case "Mago":
                int danioMagico = 15 * efecto;
                objetivo.recibirDanio(danioMagico);
                mensaje = "lanzó un hechizo mágico";
                break;
            case "Curandero":
                int curacion = 20 * efecto;
                this.setPuntosVida(this.getPuntosVida() + curacion);
                mensaje = "se curó a sí mismo";
                break;
            case "Arquero":
                int danioFlecha = 10 * efecto;
                objetivo.recibirDanio(danioFlecha);
                mensaje = "disparó una flecha precisa";
                break;
            default:
                mensaje = "usó habilidad especial";
        }
        
        Main.mostrarMensaje(this.getNombre() + " " + mensaje + "!");
    }
    
    @Override
    public void tomarTurno() {
        // La implementación específica de la IA estará en Batalla
        // Este método se mantiene para polimorfismo
    }
    
    @Override
    public void recibirDanio(int danio) {
        // Los jefes reciben menos daño
        int danioFinal = esJefe ? danio / 2 : danio;
        super.recibirDanio(danioFinal);
    }
    
    @Override
    public String toString() {
        String jefeStr = esJefe ? " [JEFE]" : "";
        return super.toString() + " [Tipo: " + tipo + "]" + jefeStr;
    }
}