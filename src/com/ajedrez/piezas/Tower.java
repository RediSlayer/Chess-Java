package com.ajedrez.piezas;
import com.ajedrez.modelo.Color;
import com.ajedrez.modelo.Tablero;

public class Tower extends Pieza{
    //Constructor
    public Tower(Color color, int fila, int columna){
        super(color, fila, columna);
    }

    //Getter
    @Override
    public char getSimbolo(){
        if(this.getColorPieza() == Color.BLANCO){
            return 'T';
        }else{
            return 't';
        }
    }

    //Movimiento de la torre
    @Override
    public boolean isMovimientoValido(Tablero tablero, int filaDestino, int columnaDestino) {
        return isDestinoEnElTablero(filaDestino, columnaDestino) && ((filaDestino == this.getFila()) ^ (columnaDestino == this.getColumna())) && isCaminoLibre(tablero, filaDestino, columnaDestino) && !isOcupadoPorMi(tablero, filaDestino, columnaDestino);
    }

}