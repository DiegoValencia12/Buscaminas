/*
NOMBRE: Diego Valencia Figueroa
PROYECTO: Buscaminas
FECHA: 16 de diciembre del 2025
FUNCIÓN: El juego consiste en un tablero que representa un campo donde se han colocado minas que pueden explotar si se destapa su
posición. El objetivo del juego es determinar las posiciones donde hay minas para no tocarlas y abrir las posiciones que
no tienen minas. El jugador gana el juego cuando ha logrado abrir todas las casillas que no tienen minas.
El jugador pierde el juego cuando intenta destapar una casilla (posición x,y) que contiene una mina. 
 */
public enum Nivel{
    PRINCIPIANTE(8,6.4,6.4),
    BASICO(15,33.75,45),
    MEDIO(30,100,225),
    AVANZADO(50,625,1000);

    private final int DIMENSION;
    private final double MINASMIN;
    private final double MINASMAX;

    Nivel(int dimension, double minasmin, double minasmax){
        this.DIMENSION = dimension;
        this.MINASMIN = minasmin;
        this.MINASMAX = minasmax;
    }

    public int getDimension(){return this.DIMENSION;}
    public double getMinasMin(){return this.MINASMIN;}
    public double getMinasMax(){return this.MINASMAX;}
}