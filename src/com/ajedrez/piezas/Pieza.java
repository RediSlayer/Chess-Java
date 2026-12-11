package com.ajedrez.piezas;
import com.ajedrez.modelo.Color;
import com.ajedrez.modelo.Tablero;

public abstract class Pieza{

    //Atributos protejidos para que los hijos tengan acceso
    protected final Color colorPieza;
    public static final int TAMANO_TABLERO = 8;
    protected int fila;
    protected int columna;
    protected boolean haMovido;

    //Constructor de la clase padre
    public Pieza(Color color, int fila, int columna){
        haMovido = false;
        this.colorPieza = color;
        this.fila = fila;
        this.columna = columna;
    }

    //Getters
    public int getFila(){ return this.fila;}
    public int getColumna(){ return this.columna;}
    public Color getColorPieza(){ return this.colorPieza;}
    public boolean isHaMovido(){ return this.haMovido;}

    //Setters
    public void setHaMovido(boolean estado){this.haMovido = estado;}

    //Setter para mover la pieza (La lógica se encargaran las piezas)
    public void setPosicion(int fila, int columna){
        this.fila = fila;
        this.columna = columna;
        this.haMovido = true;
    }

    //Metodos abstractos para heredar
    public abstract boolean isMovimientoValido(Tablero tablero, int filaDestino, int columnaDestino);
    public abstract char getSimbolo();

    //Para que este en los limites del tablero (Max consejo)
    protected boolean isDestinoEnElTablero(int fila, int columna){
        return (fila >= 0 && fila < TAMANO_TABLERO) && (columna >= 0 && columna < TAMANO_TABLERO);
    }

    //Para saber si la casilla esta ocupada por una pieza mia
    protected boolean isOcupadoPorMi(Tablero tablero, int fila, int columna){
        Pieza destino = tablero.getPieza(fila, columna);
        return destino != null && destino.getColorPieza() == this.colorPieza;
    }

    //Metodo que nos ayudara para saber hasta cuando la pieza tiene camino libre
    protected boolean isCaminoLibre(Tablero tablero, int filaDestino, int columnaDestino){
        int diferenciaFila = filaDestino - this.fila;
        int diferenciaColumna = columnaDestino - this.columna;

        //Devuelve el signo: 1 si es positivo, -1 si es negativo o 0 si es 0
        int pasoFila = (int) Math.signum(diferenciaFila); //Usamos el casting, signum es solo con doubles
        int pasoColumna = (int) Math.signum(diferenciaColumna);//Lo mismo

        //Empezamos en la casilla siguiente a la de la pieza
        int f = this.fila + pasoFila;
        int c = this.columna + pasoColumna;

        //Bucle que comprueba el camino (sin incluir la casilla destino)
        while(f != filaDestino || c != columnaDestino){
            if (tablero.getPieza(f, c) != null){
                return false;
            }
            f += pasoFila;
            c += pasoColumna;
        }
        return true;
    }
}