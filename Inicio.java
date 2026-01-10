/*
NOMBRE: Diego Valencia Figueroa
PROYECTO: Buscaminas
FECHA: 16 de diciembre del 2025
FUNCIÓN: El juego consiste en un tablero que representa un campo donde se han colocado minas que pueden explotar si se destapa su
posición. El objetivo del juego es determinar las posiciones donde hay minas para no tocarlas y abrir las posiciones que
no tienen minas. El jugador gana el juego cuando ha logrado abrir todas las casillas que no tienen minas.
El jugador pierde el juego cuando intenta destapar una casilla (posición x,y) que contiene una mina. 
 */
public class Inicio{

    private Jugador j1;
    private Tablero tablero;

    private String ingresarNombre(){
        String regex = "^[A-Za-zÁÉÍÓÚáéíóúÑñ]+$";
        while(true){
            System.out.print("Ingresar nombre del jugador: ");
            String nombre = Keyboard.readString();

            if(nombre.matches(regex))
                {return nombre;}
            else
                {System.out.println("ERROR. Ingrese un nombre válido.");}
        }
    }

    private Nivel elegirNivel(){
        while(true){
            try{
                System.out.print("Elige el nivel de dificultad(PRINCIPIANTE, BASICO, MEDIO, AVANZADO): ");
                String nivel = Keyboard.readString().toUpperCase();
                return Nivel.valueOf(nivel);//Devuelve el nivel seleccionado
            }catch(Exception e){System.out.println("ERROR. Ingrese un nivel válido.");}
        }
    }

    private Coordenada obtenerCoordenada(Nivel nivel){
        String regex = "^[0-9]+,[0-9]+,[abmdABMD]$";

        while (true){
            System.out.print("Ingresa coordenada (f,c,acción): ");
            String coord = Keyboard.readString().trim();

            //Validar el formato con regex
            if (!coord.matches(regex))
                {System.out.println("Formato inválido. Usa: f,c,accion  (a,b,m,d)");}
            //Separar componentes
            try {
                String[] partes = coord.split(",");
                int f = Integer.parseInt(partes[0]);//Filas
                int c = Integer.parseInt(partes[1]);//Columnas
                char a = partes[2].toLowerCase().charAt(0);//Acción
                if(f < 0 || f >= nivel.getDimension() || c < 0 || c >= nivel.getDimension()){
                    System.out.println("Coordenada fuera del tablero (0 - " + (nivel.getDimension() - 1) + ")");
                    continue;
                }
                return new Coordenada(f, c, a);
            } catch (Exception e) {
                System.out.println("Error al procesar la coordenada. Intenta de nuevo.");
                continue;
            }
        }
    }



    private void finalizarPartida(Jugador jugador, Tablero tablero, Nivel nivel){
        jugador.terminarTiempo();//Termina el tiempo del usuario
        long tiempo = jugador.getTiempoTotal();//Obtenemos el tiempo total del juego

        int puntosBase = switch (nivel){ //Puntos iniciales según la dificultad
            case PRINCIPIANTE -> 200;
            case BASICO -> 150;
            case MEDIO -> 100;
            case AVANZADO -> 50;
        };

        int celdasAbiertas = tablero.getCeldasAbiertas();//Obtenemos las celdas abiertas del tablero
        int penalizacionTiempo = (int) (tiempo / 10);//Cada 10 seg resta 1 pto
        int puntos = puntosBase + (celdasAbiertas * 2) - penalizacionTiempo;//Total de puntos

        if (!tablero.haGanado()){puntos = 0;}//Pierde = 0 puntos

        jugador.agregarPuntos(puntos);//Le suman los puntos obtenidos al jugador
        System.out.println("\n--- RESUMEN DE LA PARTIDA ---\n");
        System.out.println(jugador);//Imprimir los datos
    }


    public void iniciarNivel(){
        String nombre = ingresarNombre();
        j1 = new Jugador(nombre);//Ingresar el nombre del jugador
        switch(elegirNivel()){ //Seleccionar el nivel
            case PRINCIPIANTE:
                iniciarJuego(Nivel.PRINCIPIANTE);
                break;
            case BASICO:
                iniciarJuego(Nivel.BASICO);
                break;
            case MEDIO:
                iniciarJuego(Nivel.MEDIO);
                break;
            case AVANZADO:
                iniciarJuego(Nivel.AVANZADO);
                break;
        }
    }

    private void iniciarJuego(Nivel nivel){
        j1.iniciarTiempo();//Iniciar tiempo del jugador
        tablero = new Tablero(nivel);//Crear el tablero según el nivel
        System.out.println(tablero);//Imprimir el tablero inicial

        while (!tablero.terminarJuego()){//Mientras el juego no haya terminado
            Coordenada coordenada = obtenerCoordenada(nivel);//obtener coordenada
            tablero.realizarJugada(coordenada);//Realizar la jugada
            System.out.println(tablero);//Imprimir el tablero
        }
        System.out.println("Juego terminado");
        if (tablero.haGanado())
            {System.out.println("¡FELICIDADES, GANASTE!");}
        else
            {System.out.println("PERDISTE... explotaste una mina.");}
        finalizarPartida(j1, tablero, nivel);
    }

}