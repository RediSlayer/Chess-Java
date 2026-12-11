package com.ajedrez.piezas;
import com.ajedrez.modelo.Color;
import com.ajedrez.modelo.Tablero;

public class Knight extends Pieza {
    //Constructor
    public Knight(Color color, int fila, int columna){
        super(color, fila, columna);
    }

    //Getter
    @Override
    public char getSimbolo(){
        if(this.getColorPieza() == Color.BLANCO){
            return 'N';
        }else{
            return 'n';
        }
    }

    //Movimiento del caballo
    @Override
    public boolean isMovimientoValido(Tablero tablero, int filaDestino, int columnaDestino) {
        //Calculamos las diferencias como alfil ya que el caballo hace casi igual (L)
        int diferenciaFila = Math.abs(filaDestino - this.getFila());
        int diferenciaColumna = Math.abs(columnaDestino - this.getColumna());
        return isDestinoEnElTablero(filaDestino, columnaDestino)
                && !isOcupadoPorMi(tablero, filaDestino, columnaDestino)
                && ((diferenciaFila == 2 && diferenciaColumna == 1) || (diferenciaFila == 1 && diferenciaColumna == 2));
    }
}