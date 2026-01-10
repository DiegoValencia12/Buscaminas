/*
NOMBRE: Diego Valencia Figueroa
PROYECTO: Buscaminas
FECHA: 16 de diciembre del 2025
FUNCIÓN: El juego consiste en un tablero que representa un campo donde se han colocado minas que pueden explotar si se destapa su
posición. El objetivo del juego es determinar las posiciones donde hay minas para no tocarlas y abrir las posiciones que
no tienen minas. El jugador gana el juego cuando ha logrado abrir todas las casillas que no tienen minas.
El jugador pierde el juego cuando intenta destapar una casilla (posición x,y) que Ɵene una mina. 
 */
public class Jugador {
    private final String NOMBRE;
    private int puntos;
    private long tiempoInicio;
    private long tiempoFin;

    public Jugador(String nombre){
        this.NOMBRE = nombre;
        this.puntos = 0;
    }

    public void iniciarTiempo(){tiempoInicio = System.currentTimeMillis();}
    public void terminarTiempo(){tiempoFin = System.currentTimeMillis();}
    public long getTiempoTotal(){return(tiempoFin - tiempoInicio)/1000;}//Segundos
    public void agregarPuntos(int puntosGanados){this.puntos += puntosGanados;}
    public int getPuntos(){return puntos;}
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("Jugador: ").append(NOMBRE).append('\n');
        sb.append("Puntos: ").append(puntos).append('\n');
        sb.append("Tiempo jugado: ").append(getTiempoTotal()).append(" segundos").append('\n');
        return sb.toString();
    }
}
