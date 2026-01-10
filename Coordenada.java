/*
NOMBRE: Diego Valencia Figueroa
PROYECTO: Buscaminas
FECHA: 16 de diciembre del 2025
FUNCIÓN: El juego consiste en un tablero que representa un campo donde se han colocado minas que pueden explotar si se destapa su
posición. El objetivo del juego es determinar las posiciones donde hay minas para no tocarlas y abrir las posiciones que
no tienen minas. El jugador gana el juego cuando ha logrado abrir todas las casillas que no tienen minas.
El jugador pierde el juego cuando intenta destapar una casilla (posición x,y) que contiene una mina. 
 */
public class Coordenada {
    private final int FILA;
    private final int COLUMNA;
    private final char ACCION;

    public Coordenada(int fila, int col, char accion) {
        this.FILA = fila;
        this.COLUMNA = col;
        this.ACCION = accion;
    }

    public int getFila(){return FILA;}
    public int getCol(){return COLUMNA;}
    public char getAccion(){return ACCION;}
}