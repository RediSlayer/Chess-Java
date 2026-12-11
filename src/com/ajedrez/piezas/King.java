package com.ajedrez.piezas;
import com.ajedrez.modelo.Color;
import com.ajedrez.modelo.Tablero;

public class King extends Pieza{
    //Constructor
    public King(Color color, int fila, int columna){
        super(color, fila, columna);
    }

    @Override
    public char getSimbolo(){ return ((this.getColorPieza() == Color.BLANCO) ? 'K' : 'k');}

    @Override
    public boolean isMovimientoValido(Tablero tablero, int filaDestino, int columnaDestino){
        int diferenciaFila = Math.abs(filaDestino - this.getFila());
        int diferenciaColumna = Math.abs(columnaDestino - this.getColumna());
        return isDestinoEnElTablero(filaDestino, columnaDestino)
                && diferenciaFila <= 1
                && diferenciaColumna <= 1
                && diferenciaFila + diferenciaColumna > 0
                && !isOcupadoPorMi(tablero, filaDestino, columnaDestino);
    }
}