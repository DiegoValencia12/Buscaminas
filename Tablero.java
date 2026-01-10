/*
NOMBRE: Diego Valencia Figueroa
PROYECTO: Buscaminas
FECHA: 16 de diciembre del 2025
FUNCIÓN: El juego consiste en un tablero que representa un campo donde se han colocado minas que pueden explotar si se destapa su
posición. El objetivo del juego es determinar las posiciones donde hay minas para no tocarlas y abrir las posiciones que
no tienen minas. El jugador gana el juego cuando ha logrado abrir todas las casillas que no tienen minas.
El jugador pierde el juego cuando intenta destapar una casilla (posición x,y) que contiene una mina. 
 */
import java.util.Random;

public class Tablero{
    private Celda[][] matriz;
    private final Nivel NIVEL;
    private Random random = new Random();
    private int celdasSinMina;//Total de celdas NO mina
    private int celdasAbiertasSinMina;//Cuántas NO mina ya se han abierto
    private int totalMinas;//Para saber cuántas minas se colocaron
    private boolean juegoTerminado;
    
    private final int[][] DIRECCIONES = {//Recorre las 8 celdas alrededor
        {0,1},{-1,1},{-1,0},{-1,-1},
        {0,-1},{1,-1},{1,0},{1,1}
    };

    public Tablero(Nivel nivel){
        this.NIVEL = nivel;
        this.juegoTerminado = false;//Inicializamos el juego como NO terminado
        matriz = new Celda[NIVEL.getDimension()][NIVEL.getDimension()];
        for(int i=0; i<NIVEL.getDimension(); i++){
            for(int j=0; j<NIVEL.getDimension(); j++)
                {matriz[i][j] = new Celda();} //Se crea el tablero
        }
        totalMinas = totalMinas();//Obtenemos el total de minas a colocar
        colocarMinas(0, totalMinas);//Colocamos las minas aleatoriamente
        for(int i = 0; i < NIVEL.getDimension(); i++){
            for (int j = 0; j < NIVEL.getDimension(); j++){
                if (!matriz[i][j].tieneMina())//Si no tiene mina calculamos minas alrededor
                    {matriz[i][j].setMinasAlrededor(contarMinasAlrededor(i, j));}
            }
        }
        int totalCeldas = NIVEL.getDimension() * NIVEL.getDimension();//Obtenemos el total de celdas
        celdasSinMina = totalCeldas - totalMinas;//Calculamos cuántas celdas no tienen mina
        celdasAbiertasSinMina = 0;
    }

    private int totalMinas(){//Usamos random para obtener un número entre el mínimo y máximo de minas
        int minasMin = (int) NIVEL.getMinasMin();
        int minasMax = (int) NIVEL.getMinasMax();
        return random.nextInt(minasMax-minasMin+1)+minasMin;
    }

    public boolean terminarJuego(){return juegoTerminado;}
    //El jugador ha ganado cuando ha abierto todas las celdas sin mina
    public boolean haGanado(){return celdasAbiertasSinMina == celdasSinMina;}

    private void colocarMinas(int n, int total){
        if(n<total){
            int f = random.nextInt(NIVEL.getDimension());
            int c = random.nextInt(NIVEL.getDimension());

            if(!matriz[f][c].tieneMina()){//Si la celda no tiene mina, colocarla
                matriz[f][c].ponerMina();
                colocarMinas(n+1, total);//Recursividad aumentando n+1
            }else{
            colocarMinas(n, total);}//Buscar otra posición
        }
        
        
    }

    private int contarMinasAlrededor(int f, int c){
        int contador = 0;
        for(int[] direccion : DIRECCIONES){//Recorrer las 8 direcciones
            int nuevaFila = f + direccion[0];
            int nuevaColumna = c + direccion[1];
            if(nuevaFila >= 0 && nuevaFila < NIVEL.getDimension() &&//Verificar límites
               nuevaColumna >= 0 && nuevaColumna < NIVEL.getDimension()){
                if(matriz[nuevaFila][nuevaColumna].tieneMina()){//Si hay mina, contarla
                    contador++;
                }
            }
        }
        return contador;
    }
    
    private Estado revelar(int f, int c) {
        //Validar coordenadas dentro del tablero
        if(f < 0 || f >= NIVEL.getDimension() || c < 0 || c >= NIVEL.getDimension())
            {return null;}
        else{//Si está dentro de los límites
            if(matriz[f][c].getEstado() == Estado.ABIERTA || matriz[f][c].getEstado() == Estado.BLOQUEADA)
                {return matriz[f][c].getEstado();}//No abrir si está bloqueada o ya abierta
            else{//Si está cerrada
                matriz[f][c].abrir();//Abrir la celda

                if(matriz[f][c].tieneMina()){//Si tiene mina se pierde el juego
                juegoTerminado = true;
                System.out.println("¡BOOM! Pisaste una mina.");
                return matriz[f][c].getEstado();
                }else{//Si no tiene mina
                    celdasAbiertasSinMina++;//Contar la celda abierta sin mina
                    
                    if(haGanado()){//Verificar si se ha ganado
                        juegoTerminado = true;
                        System.out.println("¡Felicidades! Has abierto todas las celdas seguras. Ganaste!");
                        return matriz[f][c].getEstado();
                    }else{//Si todavia no se ha ganado
                        if(matriz[f][c].getMinasAlrededor() == 0){//Expandir recursivamente solo si la celda está vacía
                            for(int[] d : DIRECCIONES){
                                int nf = f + d[0];
                                int nc = c + d[1];
                                // Solo llamar a la recursión si la celda vecina es válida y cerrada
                                if(nf >= 0 && nf < NIVEL.getDimension() && nc >= 0 && nc < NIVEL.getDimension()) {
                                    Celda vecina = matriz[nf][nc];
                                    if(vecina.getEstado() == Estado.CERRADA) {
                                        revelar(nf, nc); // recursión segura
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return matriz[f][c].getEstado();
    }

        

    public void realizarJugada(Coordenada coordenada){
        int f = coordenada.getFila();//Obtener fila, columna y acción
        int c = coordenada.getCol();
        char a = coordenada.getAccion();
        // Validar que la coordenada esté dentro del tablero
        if (f<0 || f>=NIVEL.getDimension() || c<0 || c>=NIVEL.getDimension()){
            System.out.println("Coordenada fuera del tablero (0 - " + (NIVEL.getDimension() - 1) + ")");
            return;
        }

        switch(a){//Realizar acción según lo indicado

            case 'd'://Desbloquear
                if (matriz[f][c].getEstado()!=Estado.BLOQUEADA)//Si la celda ya estaba desbloqueada
                    {System.out.println("La celda no está bloqueada.");}
                else{
                    matriz[f][c].desbloquear();//DEsbloquear la celda
                    System.out.println("Celda desbloqueada.");
                }
                break;

            case 'b'://Bloquear
                if(matriz[f][c].getEstado()==Estado.ABIERTA)//Si la celda esta abierta, no se puede bloquear
                    {System.out.println("No puedes bloquear una celda abierta.");}
                else if(matriz[f][c].getEstado()==Estado.BLOQUEADA)//Si la celda ya estaba bloqueada
                    {System.out.println("La celda ya está bloqueada.");}
                else{//Bloquear la celda
                    matriz[f][c].bloquear();
                    System.out.println("Celda bloqueada.");
                }
                break;

            case 'm'://Marcar
                if(matriz[f][c].getEstado()==Estado.ABIERTA)//No se puede marcar una celda abierta
                    {System.out.println("No puedes marcar una celda abierta.");}
                else if(matriz[f][c].estaMarcada())//Si la celda ya está marcada
                    {System.out.println("La celda ya está marcada.");}
                else{
                    matriz[f][c].marcar();//Marcar la celda
                    System.out.println("Celda marcada.");
                }
                break;

            case 'a'://Abrir
                Estado resultado =  revelar(f, c);
                if(resultado == null){
                    System.out.println("Coordenada fuera del tablero (0 - " + (NIVEL.getDimension() - 1) + ")");
                } else if (resultado == Estado.ABIERTA) {
                    System.out.println("Celda abierta.");
                } else if (resultado == Estado.BLOQUEADA) {
                    System.out.println("La celda está bloqueada. No se puede abrir.");
                }
                break;

            default:
                System.out.println("Acción inválida.");
        }
    }
    

    public int getCeldasAbiertas(){//Cuenta todas las celdas abiertas sin mina
        int count = 0;
        for(int f=0; f<NIVEL.getDimension(); f++){
            for(int c=0; c<NIVEL.getDimension(); c++){
            if(matriz[f][c].getEstado()==Estado.ABIERTA && !matriz[f][c].tieneMina()) {
                count++;
                }
            }
        }
    return count;
}


    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();

        //Columnas
        sb.append("    ");//Espacio inicial antes de las columnas
        for (int c = 0; c < NIVEL.getDimension(); c++)
            {sb.append(String.format("%3d", c));}
        sb.append("\n");

        //Filas
        for (int f = 0; f < NIVEL.getDimension(); f++){
            //Número de fila al inicio
            sb.append(String.format("%3d ", f));

            for (int c = 0; c < NIVEL.getDimension(); c++){
                char simbolo;

                if (matriz[f][c].getEstado() != Estado.ABIERTA){//Celda cerrada
                    if(matriz[f][c].estaMarcada())//Si está marcada
                        {simbolo = 'F';}
                    else if(matriz[f][c].getEstado()==Estado.BLOQUEADA)//Si está bloqueada
                        {simbolo = 'B';}
                    else if(matriz[f][c].tieneMina())//Si tiene mina
                        {simbolo = '*';}
                    else
                        {simbolo = '?';}//Celda cerrada sin marca ni bloqueo

                }else{ //Celda abierta
                    if(matriz[f][c].tieneMina())
                        {simbolo = '*';}
                    else {
                        int minas = matriz[f][c].getMinasAlrededor();
                        simbolo = minas == 0 ? ' ' : (char) ('0' + minas);
                    }
                }
                sb.append(String.format("%3s", simbolo));
            }
            sb.append("\n");
        }
        return sb.toString();
    }

}