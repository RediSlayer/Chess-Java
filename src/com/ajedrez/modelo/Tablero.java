package com.ajedrez.modelo;
import com.ajedrez.piezas.*;

public class Tablero{
    private int reglaMovimientosParaTablas = 0;
    private final Pieza[][] casillas = new Pieza[8][8]; //Tablero, que pondra null si no hay nada
    private int filaAlPaso = -1;//Empiezan a -1 para mostrar que no hay ningún enPassant todavia
    private int columnaAlPaso = -1;

    //Getters
    public Pieza getPieza(int fila, int columna){ return this.casillas[fila][columna];}
    public int getReglaMovimientosParaTablas(){return this.reglaMovimientosParaTablas;}
    public int getFilaAlPaso(){ return this.filaAlPaso; }
    public int getColumnaAlPaso(){ return this.columnaAlPaso; }

    //Setters
    public void setPieza(int fila, int columna, Pieza pieza){
        this.casillas[fila][columna] = pieza;
    }
    public void setCasillaAlPaso(int fila, int columna) {
        this.filaAlPaso = fila;
        this.columnaAlPaso = columna;
    }

    //Método que limpia el en passant una vez se haga cualquier otro mov
    public void limpiarCasillaAlPaso(){
        this.filaAlPaso = -1;
        this.columnaAlPaso = -1;
    }

    //Método que incrementa y resetea a 0 o de uno regla el movimiento 50
    private void incrementarContadorTablas(){
        this.reglaMovimientosParaTablas++;
    }
    private void reiniciarContadorTablas(){
        this.reglaMovimientosParaTablas = 0;
    }

    public boolean hayTablasPorCincuentaMovimientos(){
        return getReglaMovimientosParaTablas() >= 100;
    }
    //Constructor
    public Tablero(){
        this.iniciarTablero();
    }

    //Función que construye el tablero
    //Junto a los dos métodos auxiliares para facilitar la función
    public void iniciarTablero(){
        ColocarPiezasBlancas();
        ColocarPiezasNegras();
    }

    //Para afinar el problema, tener una función que lo haga solito
    //Coloca todas las piezas blancas
    //Se usa un bucle para colocar los peones de manera fácil y rapida
    private void ColocarPiezasBlancas(){
        for (int i = 0; i < Pieza.TAMANO_TABLERO; i++) {
            setPieza(6,i, new Pawn(Color.BLANCO,6, i));
        }
        setPieza(7,0, new Tower(Color.BLANCO, 7,0));
        setPieza(7,7,new Tower(Color.BLANCO, 7,7));
        setPieza(7,1,new Knight(Color.BLANCO, 7,1));
        setPieza(7,6,new Knight(Color.BLANCO, 7,6));
        setPieza(7,2, new Bishop(Color.BLANCO, 7,2));
        setPieza(7,5, new Bishop(Color.BLANCO, 7,5));
        setPieza(7,3, new Queen(Color.BLANCO, 7,3));
        setPieza(7,4, new King(Color.BLANCO,7,4));

    }


    //Función que colocara todas las piezas negras
    //Coloca las piezas como el ajedrez
    //Se usa un bucle para colocar los peones rapido y fácil
    private void ColocarPiezasNegras(){
        for (int i = 0; i < Pieza.TAMANO_TABLERO; i++) {
            setPieza(1, i, new Pawn(Color.NEGRO, 1,i));
        }
        setPieza(0,0,new Tower(Color.NEGRO, 0,0));
        setPieza(0,7,new Tower(Color.NEGRO,0,7));
        setPieza(0,1,new Knight(Color.NEGRO,0,1));
        setPieza(0,6,new Knight(Color.NEGRO,0,6));
        setPieza(0,2,new Bishop(Color.NEGRO,0,2));
        setPieza(0,5,new Bishop(Color.NEGRO, 0,5));
        setPieza(0,3,new Queen(Color.NEGRO,0,3));
        setPieza(0,4,new King(Color.NEGRO,0,4));
    }

    //Método para mover pieza
    //Se guarda la pieza en una variable para evitar escribir lo mismo veinte veces
    //Devuelve true una vez el movimiento se ejecutó
    public boolean moverPieza(int filaOrigen, int columnaOrigen, int filaDestino, int columnaDestino){
        Pieza temp = getPieza(filaOrigen, columnaOrigen);

        if(temp == null
                || !temp.isMovimientoValido(this, filaDestino, columnaDestino)
                || dejaReyEnJaque(filaOrigen, columnaOrigen, filaDestino, columnaDestino)){
            return false;
        }

        //Captura al paso: un peón que va en diagonal a una casilla vacía
        //(isMovimientoValido ya comprobó que es legal)
        boolean esAlPaso = temp instanceof Pawn
                && columnaDestino != columnaOrigen
                && getPieza(filaDestino, columnaDestino) == null;

        //El peón capturado está en la fila de origen y la columna de destino
        if(esAlPaso){
            setPieza(filaOrigen, columnaDestino, null);
        }

        setPieza(filaDestino, columnaDestino, temp);
        setPieza(filaOrigen, columnaOrigen, null);
        temp.setPosicion(filaDestino, columnaDestino);

        //La casilla al paso solo dura un turno: se guarda si el peón avanzó dos y se borra en cualquier otro caso
        if(temp instanceof Pawn && Math.abs(filaDestino - filaOrigen) == 2){
            setCasillaAlPaso((filaOrigen + filaDestino) / 2, columnaOrigen);
        }else{
            limpiarCasillaAlPaso();
        }
        return true;
    }

    //Método to string para tener el tablero en la consola
    // Los * representa que no hay nada
    //Hay espacios para evitar de que se vea todo junto
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < Pieza.TAMANO_TABLERO; i++) {
            sb.append("\n");
            for (int j = 0; j < Pieza.TAMANO_TABLERO; j++) {
                if(casillas[i][j] == null){
                    sb.append('*');
                    sb.append(' ');
                }else{
                    sb.append(casillas[i][j].getSimbolo());
                    sb.append(' ');
                }
            }
        }
        return sb.toString();
    }

    //Método que nos dice si un peón puede ser promocionado
    //Devuelve true si: El peón blanco llego a la fila 0 o el peón negro llego a la fila 7
    //Devuelve false si ninguna de estas condiciones se cumple
    public boolean puedePromocionar(int fila, int columna){
        Pieza pieza = this.getPieza(fila, columna);
        if(!(pieza instanceof Pawn)){ //Para comprobar objetos, hay que usar variable instanceof CLASS
            return false;
        }else{
            if(pieza.getColorPieza() == Color.BLANCO){
                return pieza.getFila() == 0;
            }else if (pieza.getColorPieza() == Color.NEGRO){
                return pieza.getFila() == 7;
            }
        }
        return false;
    }


    //Método que promociona peón a la pieza que elige
    //Coge tres parametros y en opción, el usuario elige la pieza que quiere
    //Devuelve true si se hizo la promoción, false si no se pudo
    public boolean promocionar(int fila, int columna, String opcion){
        if(!puedePromocionar(fila, columna)){
            return false;
        }

        opcion = opcion.trim().toLowerCase();
        Color color = this.getPieza(fila, columna).getColorPieza();
        Pieza nueva = switch (opcion) {
            case "torre" -> new Tower(color, fila, columna);
            case "caballo" -> new Knight(color, fila, columna);
            case "alfil" -> new Bishop(color, fila, columna);
            case "reina" -> new Queen(color, fila, columna);
            default -> null;
        };

        //Opción no válida: no se toca el tablero
        if(nueva == null){
            return false;
        }

        setPieza(fila, columna, nueva);
        return true;
    }

    //Método que busca el rey en el tablero
    //Devuelve la pieza del rey
    //Solo necesita el color
    public Pieza buscarRey(Color color){
        for (int i = 0; i < Pieza.TAMANO_TABLERO; i++) {
            for (int j = 0; j < Pieza.TAMANO_TABLERO; j++) {
                Pieza pieza = getPieza(i,j);
                if(pieza instanceof King && pieza.getColorPieza() == color){
                    return pieza;
                }
            }
        }
        return null;
    }

    //Método que dice si una pieza esta atacada
    //Devuelve true si esta atacada y false en caso contrario
    //Necesita la fila, la columna y el color
    public boolean isAtacada(int fila, int columna, Color defensor){
        for (int i = 0; i < Pieza.TAMANO_TABLERO; i++) {
            for (int j = 0; j < Pieza.TAMANO_TABLERO; j++) {
                Pieza pieza = getPieza(i, j);

                //Solo atacan las piezas que existen y son del bando rival
                if(pieza != null && pieza.getColorPieza() != defensor){
                    if(pieza instanceof Pawn){
                        //El peón ataca en diagonal hacia delante, haya o no pieza en el destino
                        int direccion = (pieza.getColorPieza() == Color.BLANCO) ? -1 : 1;
                        if(fila == pieza.getFila() + direccion
                                && Math.abs(columna - pieza.getColumna()) == 1){
                            return true;
                        }
                    }else if(pieza.isMovimientoValido(this, fila, columna)){
                        return true;
                    }
                }
            }
        }
        return false;
    }

    //Método que detecta si el rey esta en jaque
    //Devuelve true si esta en jaque y false si no
    //Solo necesita el Color de la pieza
    public boolean isJaque(Color color){
        Pieza rey = buscarRey(color);
        if(rey == null){
            return false;
        }else{
            return isAtacada(rey.getFila(), rey.getColumna(),color);
        }
    }
    //Método que detecta si el movimiento deja en jaque
    //Devuelve true si deja en jaque y false si no lo deja
    //Necesita la fila la columna y el color
    public boolean dejaReyEnJaque(int filaOrigen, int columnaOrigen, int filaDestino, int columnaDestino){
        Pieza pieza = getPieza(filaOrigen, columnaOrigen);
        if(pieza == null){
            return false;
        }
        Color color = pieza.getColorPieza();

        //1. Guardamos la pieza capturada (o puede ser null)
        Pieza capturada = getPieza(filaDestino, columnaDestino);
        boolean haMovidoAntes = pieza.isHaMovido();

        //Captura al paso: el peón capturado no está en el destino, sino al lado del origen
        boolean esAlPaso = pieza instanceof Pawn
                && columnaDestino != columnaOrigen
                && capturada == null;
        Pieza peonAlPaso = esAlPaso ? getPieza(filaOrigen, columnaDestino) : null;

        //2. Simulamos el movimiento
        if(esAlPaso){
            setPieza(filaOrigen, columnaDestino, null);
        }
        setPieza(filaDestino, columnaDestino, pieza);
        setPieza(filaOrigen, columnaOrigen, null);
        pieza.setPosicion(filaDestino,columnaDestino);

        //3. Evaluamos si es jaque o no
        boolean resultado = isJaque(color);

        //4. Deshacemos todo lo que hicimos
        setPieza(filaOrigen,columnaOrigen, pieza);
        setPieza(filaDestino, columnaDestino, capturada);
        if(esAlPaso){
            setPieza(filaOrigen, columnaDestino, peonAlPaso);
        }
        pieza.setPosicion(filaOrigen, columnaOrigen);
        pieza.setHaMovido(haMovidoAntes);

        //5. Paso final: Devolvemos el resultado tras deshacer todo
        return resultado;
    }

    //Método que calcula si hay movimientos legales
    //Necesita el Color del rey
    //Devuelve true si tiene movimientos legales, false en el caso contrario
    public boolean tieneMovimientosLegales(Color color){
        for (int i = 0; i < Pieza.TAMANO_TABLERO; i++) {
            for (int j = 0; j < Pieza.TAMANO_TABLERO; j++) {
                Pieza pieza = getPieza(i, j);

                //Solo probamos destinos con piezas del jugador (O sea hay que poner antes esta condición)
                if(pieza != null && pieza.getColorPieza() == color){
                    for (int k = 0; k < Pieza.TAMANO_TABLERO; k++) {
                        for (int l = 0; l < Pieza.TAMANO_TABLERO; l++) {
                            if(pieza.isMovimientoValido(this, k, l) && !dejaReyEnJaque(i, j, k, l)){
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    //Método que verifica si es jaque mate
    //Necesita el color del rey en jaque
    //Devuelve true si es jaque mate y false si no hay jaque mate
    public boolean isJaqueMate(Color color){
        return isJaque(color) && !tieneMovimientosLegales(color);
    }

    //Método que verfica si es tablas por rey ahogado
    //Necesita el color del rey que esta ahogado
    //Devuelve true si esta ahogado y false en el caso contrario
    public boolean isReyAhogado(Color color){
        return !isJaque(color) && !tieneMovimientosLegales(color);
    }

    //Método que reune las condiciones para saber si puede enrocar
    //Necesita el color del rey
    //Devuelve true si una de las torres no se ha movido ni el rey y false si se han movido
    public boolean puedeEnrocar(Color color, boolean corto){
        int fila = (color == Color.BLANCO) ? 7 : 0;
        int columnaTorre = corto ? 7 : 0;
        int paso = corto ? 1 : -1; //Dirección del rey: derecha (corto) o izquierda (largo)

        Pieza rey = getPieza(fila, 4);
        Pieza torre = getPieza(fila, columnaTorre);

        //1. Rey y torre en su sitio, del color y sin haberse movido
        if(!(rey instanceof King) || rey.getColorPieza() != color || rey.isHaMovido()){
            return false;
        }
        if(!(torre instanceof Tower) || torre.getColorPieza() != color || torre.isHaMovido()){
            return false;
        }

        //2. Casillas entre el rey y la torre vacías
        for (int c = 4 + paso; c != columnaTorre; c += paso) {
            if(getPieza(fila, c) != null){
                return false;
            }
        }

        //3 y 4. El rey no está en jaque, ni pasa ni termina en una casilla atacada
        return !isJaque(color)
                && !isAtacada(fila, 4 + paso, color)
                && !isAtacada(fila, 4 + 2 * paso, color);
    }

    //Método que deja enrocar
    //Necesita el color y hacia que lado, true si es corto false si no
    //devuelve true una vez se haya enrocado
    public boolean enrocar(Color color, boolean corto){
        //Si no se puede enrocar...
        if(!puedeEnrocar(color, corto)){
            return false;
        }

        //Guardamos la posición en función del rey
        int fila = (color == Color.BLANCO) ? 7 : 0;
        int columnaTorreOrigen = corto ? 7 : 0;
        int columnaReyDestino = corto ? 6 : 2;
        int columnaTorreDestino = corto ? 5 : 3;

        //Guardamos rey y torre que van a hacer el enroque
        Pieza rey = getPieza(fila, 4);
        Pieza torre = getPieza(fila, columnaTorreOrigen);

        //Mover el rey
        setPieza(fila, columnaReyDestino, rey);
        setPieza(fila, 4, null);
        rey.setPosicion(fila, columnaReyDestino);

        //Mover la torre
        setPieza(fila, columnaTorreDestino, torre);
        setPieza(fila, columnaTorreOrigen, null);
        torre.setPosicion(fila, columnaTorreDestino);

        return true;
    }

}