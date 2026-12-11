package com.ajedrez.vista;

import com.ajedrez.modelo.Color;
import com.ajedrez.modelo.Tablero;
import com.ajedrez.piezas.*;

import javax.swing.*;
import java.awt.*;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class TableroGrafico extends JFrame {
    private static final int TAILLE = 8;
    private final CasillaDePieza[][] casillas = new CasillaDePieza[TAILLE][TAILLE];
    private final Tablero tableroLogico;
    private final Map<String, ImageIcon> iconos = new HashMap<>();

    private CasillaDePieza casillaSeleccionada = null;
    private Color turno = Color.BLANCO;
    private boolean finPartida = false;

    public TableroGrafico(Tablero tableroLogico) {
        this.tableroLogico = tableroLogico;

        setTitle("Ajedrez de Redi - Turno: " + turno);
        setSize(640, 640);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(TAILLE, TAILLE));

        cargarIconos();
        inicializarCasillas();
        actualizarTablero();

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void cargarIconos() {
        String[] nombres = {
                "pw", "pb", "tw", "tb", "nfw", "nfb",
                "bw", "bb", "qw", "qb", "kw", "kb"
        };

        for (String nombre : nombres) {
            URL url = getClass().getResource("../ressources/" + nombre + ".png");
            if (url == null) {
                url = getClass().getResource("/" + nombre + ".png");
            }
            if (url != null) {
                Image img = new ImageIcon(url).getImage().getScaledInstance(64, 64, Image.SCALE_SMOOTH);
                iconos.put(nombre, new ImageIcon(img));
            } else {
                System.err.println("No se encontró la imagen: " + nombre + ".png");
            }
        }
    }

    private void inicializarCasillas() {
        for (int i = 0; i < TAILLE; i++) {
            for (int j = 0; j < TAILLE; j++) {
                CasillaDePieza casilla = new CasillaDePieza(i, j);
                casilla.addActionListener(e -> alHacerClick(casilla));
                casillas[i][j] = casilla;
                add(casilla);
            }
        }
    }

    private void alHacerClick(CasillaDePieza casilla) {
        if (finPartida) return;

        int fila = casilla.getFila();
        int col = casilla.getColumna();
        Pieza piezaPulsada = tableroLogico.getPieza(fila, col);

        // 1. Primer clic: seleccionar pieza propia
        if (casillaSeleccionada == null) {
            if (piezaPulsada != null && piezaPulsada.getColorPieza() == turno) {
                casillaSeleccionada = casilla;
                casilla.setBackground(new java.awt.Color(246, 246, 105));
            }
            return;
        }

        // Si vuelves a pulsar otra pieza tuya, cambias la selección directamente
        if (piezaPulsada != null && piezaPulsada.getColorPieza() == turno) {
            restaurarColorCasilla(casillaSeleccionada);
            casillaSeleccionada = casilla;
            casilla.setBackground(new java.awt.Color(246, 246, 105));
            return;
        }

        // 2. Segundo clic: intentar ejecutar la jugada
        int filaOrigen = casillaSeleccionada.getFila();
        int colOrigen = casillaSeleccionada.getColumna();
        Pieza piezaOrigen = tableroLogico.getPieza(filaOrigen, colOrigen);
        boolean jugadaHecha = false;

        // Comprobar si el usuario intenta enrocar moviendo el Rey 2 casillas
        if (piezaOrigen instanceof King && filaOrigen == fila && Math.abs(col - colOrigen) == 2) {
            boolean corto = (col == 6);
            jugadaHecha = tableroLogico.enrocar(turno, corto);
        } else {
            jugadaHecha = tableroLogico.moverPieza(filaOrigen, colOrigen, fila, col);
        }

        restaurarColorCasilla(casillaSeleccionada);
        casillaSeleccionada = null;

        if (jugadaHecha) {
            actualizarTablero();

            // Comprobar promoción de peón usando tu método de Tablero
            if (tableroLogico.puedePromocionar(fila, col)) {
                pedirPromocion(fila, col);
                actualizarTablero();
            }

            // Cambiar turno y comprobar estado de la partida (igual que tu Main)
            Color anterior = turno;
            turno = (turno == Color.BLANCO) ? Color.NEGRO : Color.BLANCO;
            setTitle("Ajedrez de Redi - Turno: " + turno);

            if (tableroLogico.isJaqueMate(turno)) {
                finPartida = true;
                JOptionPane.showMessageDialog(this, "¡JAQUE MATE! Gana " + anterior + ".");
            } else if (tableroLogico.isReyAhogado(turno)) {
                finPartida = true;
                JOptionPane.showMessageDialog(this, "¡AHOGADO! Tablas.");
            } else if (tableroLogico.isJaque(turno)) {
                setTitle("Ajedrez de Redi - ¡JAQUE al rey " + turno + "!");
            }
        }
    }

    private void pedirPromocion(int fila, int col) {
        String[] opciones = {"reina", "torre", "alfil", "caballo"};
        int seleccion = JOptionPane.showOptionDialog(
                this,
                "¡Promoción! Elige pieza:",
                "Coronación",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                opciones,
                opciones[0]
        );
        String elegida = (seleccion >= 0) ? opciones[seleccion] : "reina";
        tableroLogico.promocionar(fila, col, elegida);
    }

    private void restaurarColorCasilla(CasillaDePieza casilla) {
        int f = casilla.getFila();
        int c = casilla.getColumna();
        casilla.setBackground((f + c) % 2 == 0
                ? new java.awt.Color(240, 217, 181)
                : new java.awt.Color(181, 136, 99));
    }

    public void actualizarTablero() {
        for (int i = 0; i < TAILLE; i++) {
            for (int j = 0; j < TAILLE; j++) {
                Pieza pieza = tableroLogico.getPieza(i, j);
                if (pieza != null) {
                    casillas[i][j].setIcon(iconos.get(obtenerClavePieza(pieza)));
                } else {
                    casillas[i][j].setIcon(null);
                }
            }
        }
    }

    private String obtenerClavePieza(Pieza pieza) {
        String color = (pieza.getColorPieza() == Color.BLANCO) ? "w" : "b";
        if (pieza instanceof Pawn) return "p" + color;
        if (pieza instanceof Tower) return "t" + color;
        if (pieza instanceof Knight) return "nf" + color;
        if (pieza instanceof Bishop) return "b" + color;
        if (pieza instanceof Queen) return "q" + color;
        if (pieza instanceof King) return "k" + color;
        return "";
    }
}