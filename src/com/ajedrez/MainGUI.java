package com.ajedrez;

import com.ajedrez.modelo.Tablero;
import com.ajedrez.vista.TableroGrafico;
import javax.swing.SwingUtilities;

public class MainGUI {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Tablero tablero = new Tablero();
            // Si en tu Tablero las piezas se colocan con un método aparte
            // (ej. tablero.inicializarTablero()), llámalo aquí antes de abrir la ventana.
            new TableroGrafico(tablero);
        });
    }
}