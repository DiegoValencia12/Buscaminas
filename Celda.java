/*
NOMBRE: Diego Valencia Figueroa
PROYECTO: Buscaminas
FECHA: 16 de diciembre del 2025
FUNCIÓN: El juego consiste en un tablero que representa un campo donde se han colocado minas que pueden explotar si se destapa su
posición. El objetivo del juego es determinar las posiciones donde hay minas para no tocarlas y abrir las posiciones que
no tienen minas. El jugador gana el juego cuando ha logrado abrir todas las casillas que no tienen minas.
El jugador pierde el juego cuando intenta destapar una casilla (posición x,y) que contiene una mina. 
 */
public class Celda{
    private boolean mina, marcada;
    private int minasAlrededor;
    private Estado estado;

    public Celda(){
        this.mina = false;
        this.minasAlrededor = 0;
        this.estado = Estado.CERRADA;
        this.marcada = false;
    }

    public boolean tieneMina(){return this.mina;}
    public void ponerMina(){this.mina = true;}

    public Estado getEstado(){return this.estado;}

    public void bloquear(){
        if(this.estado == Estado.CERRADA)
            {this.estado = Estado.BLOQUEADA;}
    }

    public void desbloquear(){
        if(this.estado == Estado.BLOQUEADA)
            {this.estado = Estado.CERRADA;}
    }

    public void abrir(){
        if(this.estado != Estado.BLOQUEADA)
            {this.estado = Estado.ABIERTA;}
    }

    public void marcar(){
        if(this.estado == Estado.CERRADA)
            {this.marcada = true;}
    }
    public boolean estaMarcada(){return this.marcada;}

    public int getMinasAlrededor(){return this.minasAlrededor;}
    public void setMinasAlrededor(int minasAlrededor){this.minasAlrededor = minasAlrededor;}

}