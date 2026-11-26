package com.ajedrez.modelo;
import com.ajedrez.piezas.*;

public class Tablero{
    private final Pieza[][] casillas = new Pieza[8][8]; //Tablero, que pondra null si no hay nada

    //Getters
    public Pieza getPieza(int fila, int columna){ return this.casillas[fila][columna];}

    //Setters
    public void setPieza(int fila, int columna, Pieza pieza){
        this.casillas[fila][columna] = pieza;
    }


    //Constructor
    public Tablero(){
        this.iniciarTablero();
    }

    //Función que construye el tablero
    public void iniciarTablero(){
        ColocarPiezasBlancas();
        ColocarPiezasNegras();
    }

    //Para afinar el problema, tener una función que lo haga solito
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
    public boolean moverPieza(int filaOrigen, int columnaOrigen, int filaDestino, int columnaDestino){
        //Origen fuera del tablero
        if(filaOrigen < 0 || filaOrigen >= Pieza.TAMANO_TABLERO || columnaOrigen < 0 || columnaOrigen >= Pieza.TAMANO_TABLERO){
            return false;
        }
        //Creamos un apuntador
        Pieza temp = casillas[filaOrigen][columnaOrigen];

        //No hay pieza en el origen
        if(temp == null ||!temp.isMovimientoValido(this, filaDestino, columnaDestino)){
            return false;
        }

        //Ejecutar el movimiento
        setPieza(filaDestino, columnaDestino, temp);//Agregamos la pieza la posicion dada
        casillas[filaOrigen][columnaOrigen] = null;//Aquí ponemos null para borrar la pieza
        temp.setPosicion(filaDestino, columnaDestino); //Hay que usar setPosicion() porque ahi cambiamos el estado de haMovido a true para saber que ya se movio
        return true;
    }

    //Método to string para tener el tablero en la consola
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
}