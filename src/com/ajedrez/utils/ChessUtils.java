package com.ajedrez.utils;

import com.ajedrez.piezas.Pieza;

public class ChessUtils{
    //Constantes
    private static final char[] CARACTERESDEAHASTAH = {'a','b','c','d','e','f','g','h'}; //Para todas las letras



    //Para comprobar que la expresión es correcta
    public static boolean isCasillaValida(String casilla){
        //Para evitar NullPointerException cuando no esta instanciado o StringIndexOutOfBoundsException
        if(casilla == null || casilla.length() != 2) {
            return false;
        }

        boolean cumpleCaracter = false;

        for (int i = 0; i < CARACTERESDEAHASTAH.length && !cumpleCaracter; i++) {
            if(casilla.charAt(0) == CARACTERESDEAHASTAH[i]){
                cumpleCaracter = true;
            }
        }
        //Las notaciones de momento seran de e4, n4
        return (casilla.length() == 2)
                && cumpleCaracter
                && casilla.charAt(1) >= '1'
                && casilla.charAt(1) <= '8';
    }

    //Devuelve la columna
    public static int columna(String casilla) throws IllegalArgumentException{
        if(!isCasillaValida(casilla)){
            throw new IllegalArgumentException("Expresión invalida");
        }
        int columna = 0;
        boolean encontrado = false;
        for (int i = 0; i < CARACTERESDEAHASTAH.length && !encontrado; i++) {
            if(CARACTERESDEAHASTAH[i] == casilla.charAt(0)){
                columna = i;
                encontrado = true;
            }
        }
        return columna;
    }

    public static int fila(String casilla) throws IllegalArgumentException{
        if(!isCasillaValida(casilla)){
            throw new IllegalArgumentException("Expresión invalida");
        }
        return Pieza.TAMANO_TABLERO - Character.getNumericValue(casilla.charAt(1));
    }

    public static boolean isEnroqueCorto(String texto){
        if(texto == null){
            return false;
        }else{
            String txt = texto.trim().toLowerCase();
            txt = txt.replace("0", "o");
            if(txt.equals("o-o")){
                return true;
            }else{
                return false;
            }
        }
    }

    public static boolean isEnroqueLargo(String texto){
        if(texto == null){
            return false;
        }else{
            String txt = texto.trim().toLowerCase();
            txt = txt.replace("0", "o");
            if(txt.equals("o-o-o")){
                return true;
            }else{
                return false;
            }
        }
    }
}