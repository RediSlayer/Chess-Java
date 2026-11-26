package com.ajedrez;

import java.util.Locale;
import java.util.Scanner;

import com.ajedrez.modelo.Color;
import com.ajedrez.modelo.Tablero;
import com.ajedrez.utils.ChessUtils;
import java.util.Scanner;
import static com.ajedrez.modelo.Color.BLANCO;
import static com.ajedrez.modelo.Color.NEGRO;

public class Main {

    private static ChessUtils chessUtils;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String respuesta = "";
        Tablero tablero = new Tablero();
        Color turno = BLANCO;
        while(true){
            System.out.println(tablero);
            System.out.println("El turno es de: " + turno + "\n Para anotar la jugada: e2 e4");
            respuesta = sc.nextLine().trim().toLowerCase();
            if(respuesta.equals("ak47")){
                break;
            }
            String[] partes = respuesta.split(" ");
            if(partes.length != 2){
                System.out.println("Formato incorrecto, respete bien la anotación");
                continue;
            }
            if (!ChessUtils.isCasillaValida(partes[0]) || !ChessUtils.isCasillaValida(partes[1])) {
                System.out.println("Casilla no valida (de a1 a h8).");
                continue;
            }

            int filaOrigen = ChessUtils.fila(partes[0]);
            int columnaOrigen = ChessUtils.columna(partes[0]);
            int filaDestino = ChessUtils.fila(partes[1]);
            int columnaDestino = ChessUtils.columna(partes[1]);

            if (!tablero.moverPieza(filaOrigen, columnaOrigen, filaDestino, columnaDestino)) {
                System.out.println("Movimiento no valido.");
                continue;
            }

            turno = (turno == Color.BLANCO) ? Color.NEGRO : Color.BLANCO;
        }
    }
}