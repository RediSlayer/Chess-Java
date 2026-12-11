package com.ajedrez;

import java.util.Scanner;

import com.ajedrez.modelo.Color;
import com.ajedrez.modelo.Tablero;
import com.ajedrez.piezas.Pieza;
import com.ajedrez.utils.ChessUtils;

public class Main {

    //Con la terminal de intelliJ no funciona. Debes hacer alt+f12 y pegar lo siguiente:
    //java -cp out/production/Ajedrez com.ajedrez.Main
    public static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");//El cursor sube de 11
        System.out.flush();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String respuesta = "";
        String mensaje = "";
        boolean finPartida = false;
        Tablero tablero = new Tablero();
        Color turno = Color.BLANCO;

        while (!respuesta.equals("quit") && !finPartida) {
            limpiarPantalla();
            System.out.println(tablero);
            if (!mensaje.isEmpty()) {
                System.out.println(mensaje);
                mensaje = "";
            }
            System.out.println("El turno es de: " + turno + "\n Para anotar la jugada: e2 e4 | enroque: o-o u o-o-o (quit para salir)");
            respuesta = sc.nextLine().trim().toLowerCase();

            if (!respuesta.equals("quit")) {
                boolean jugadaHecha = false;

                if (ChessUtils.isEnroqueCorto(respuesta) || ChessUtils.isEnroqueLargo(respuesta)) {
                    //Enroque: se comprueba ANTES del split, porque "o-o" es una sola palabra
                    boolean corto = ChessUtils.isEnroqueCorto(respuesta);
                    if (tablero.enrocar(turno, corto)) {
                        jugadaHecha = true;
                    } else {
                        mensaje = "Enroque no valido.";
                    }
                } else {
                    String[] partes = respuesta.split(" ");

                    if (partes.length != 2) {
                        mensaje = "Formato incorrecto, respete bien la anotación";
                    } else if (!ChessUtils.isCasillaValida(partes[0]) || !ChessUtils.isCasillaValida(partes[1])) {
                        mensaje = "Casilla no valida (de a1 a h8).";
                    } else {
                        int filaOrigen = ChessUtils.fila(partes[0]);
                        int columnaOrigen = ChessUtils.columna(partes[0]);
                        int filaDestino = ChessUtils.fila(partes[1]);
                        int columnaDestino = ChessUtils.columna(partes[1]);

                        Pieza pieza = tablero.getPieza(filaOrigen, columnaOrigen);

                        if (pieza == null || pieza.getColorPieza() != turno) {
                            mensaje = "En esa casilla no hay una pieza tuya.";
                        } else if (!tablero.moverPieza(filaOrigen, columnaOrigen, filaDestino, columnaDestino)) {
                            mensaje = "Movimiento no valido (o deja a tu rey en jaque).";
                        } else {
                            //Promoción: se repite la pregunta hasta que la opción sea válida
                            if (tablero.puedePromocionar(filaDestino, columnaDestino)) {
                                boolean promocionado = false;
                                while (!promocionado) {
                                    limpiarPantalla();
                                    System.out.println(tablero);
                                    System.out.println("¡Promoción! Elige: torre, caballo, alfil o reina");
                                    promocionado = tablero.promocionar(filaDestino, columnaDestino, sc.nextLine());
                                }
                            }
                            jugadaHecha = true;
                        }
                    }
                }

                //Común a jugada normal y enroque: cambiar turno y comprobar el estado
                if (jugadaHecha) {
                    Color anterior = turno;
                    turno = (turno == Color.BLANCO) ? Color.NEGRO : Color.BLANCO;

                    boolean enJaque = tablero.isJaque(turno);
                    boolean sinMovimientos = !tablero.tieneMovimientosLegales(turno);

                    if (enJaque && sinMovimientos) {
                        mensaje = "¡JAQUE MATE! Gana " + anterior + ".";
                        finPartida = true;
                    } else if (sinMovimientos) {
                        mensaje = "¡AHOGADO! Tablas.";
                        finPartida = true;
                    } else if (enJaque) {
                        mensaje = "¡Jaque al rey " + turno + "!";
                    }
                }
            }
        }

        //Pantalla final con el resultado
        if (finPartida) {
            limpiarPantalla();
            System.out.println(tablero);
            System.out.println(mensaje);
        }
        sc.close();
    }
}