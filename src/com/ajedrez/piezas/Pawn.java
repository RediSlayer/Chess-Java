package com.ajedrez.piezas;

import com.ajedrez.modelo.Color;
import com.ajedrez.modelo.Tablero;

public class Pawn extends Pieza{
    //Constructor
    public Pawn(Color color, int fila, int columna){
        super(color,fila,columna);
    }

    //Getter
    @Override
    public char getSimbolo(){
        if(this.getColorPieza() == Color.BLANCO){
            return 'P';
        }else{
            return 'p';
        }
    }

    //Movimiento del peón
    @Override
    public boolean isMovimientoValido(Tablero tablero, int filaDestino, int columnaDestino){
        //Fuera del tablero
        if(!isDestinoEnElTablero(filaDestino, columnaDestino)){
            return false;
        }

        //Blancas suben hacia la fila 0, negras bajan hacia la fila 7
        //if EsColorBlanco direccion = -1 sinon direccion = 1
        int direccion = (this.getColorPieza() == Color.BLANCO) ? -1 : 1;

        //Avance con signo (el peon no retrocede)
        int avance = filaDestino - this.getFila();
        int diferenciaColumna = Math.abs(columnaDestino - this.getColumna());

        Pieza destino = tablero.getPieza(filaDestino, columnaDestino);

        //Avanzar 1 casilla: misma columna y destino vacio
        boolean avanzaUno = columnaDestino == this.getColumna()
                && avance == direccion
                && destino == null;

        //Avanzar 2 casillas: solo si no se ha movido, casilla intermedia y destino vacios
        boolean avanzaDos = columnaDestino == this.getColumna()
                && avance == 2 * direccion
                && !this.haMovido
                && tablero.getPieza(this.getFila() + direccion, this.getColumna()) == null
                && destino == null;

        //Capturar: una columna al lado, una fila adelante y pieza enemiga
        boolean captura = diferenciaColumna == 1
                && avance == direccion
                && destino != null
                && destino.getColorPieza() != this.getColorPieza();

        //Para gestionar el en Passant del peón
        Pieza lateral = tablero.getPieza(this.getFila(), columnaDestino);
        boolean alPaso = diferenciaColumna == 1
                && avance == direccion
                && destino == null
                && filaDestino == tablero.getFilaAlPaso()
                && columnaDestino == tablero.getColumnaAlPaso()
                && lateral instanceof Pawn
                && lateral.getColorPieza() != this.getColorPieza();

        return avanzaUno || avanzaDos || captura ||alPaso;
    }
}