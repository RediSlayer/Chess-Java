package com.ajedrez.piezas;
import com.ajedrez.piezas.Pieza;
import com.ajedrez.modelo.Color;
import com.ajedrez.modelo.Tablero;

public class Queen extends Pieza{
    //Constructor
    public Queen(Color color, int fila, int columna){
        super(color, fila, columna);
    }

    //Getter
    @Override
    public char getSimbolo(){
        if(this.getColorPieza() == Color.BLANCO){
            return 'Q';
        }else{
            return 'q';
        }
    }

    //Movimiento de la reina (Alfil + torre)
    @Override
    public boolean isMovimientoValido(Tablero tablero, int filaDestino, int columnaDestino){
        int diferenciaFila = Math.abs(filaDestino - this.getFila());
        int diferenciaColumna = Math.abs(columnaDestino - this.getColumna());
        return isDestinoEnElTablero(filaDestino, columnaDestino)
                && (((diferenciaFila) == (diferenciaColumna) && diferenciaFila != 0) || (filaDestino == this.getFila()) ^ (columnaDestino == this.getColumna()))
                && isCaminoLibre(tablero, filaDestino, columnaDestino)
                && !isOcupadoPorMi(tablero, filaDestino, columnaDestino);
    }
}