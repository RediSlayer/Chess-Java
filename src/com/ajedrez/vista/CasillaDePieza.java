package com.ajedrez.vista;
import javax.swing.*;
import java.awt.*;
public class CasillaDePieza extends JButton {
    //Variables de fila columna
    private final int fila;
    private final int columna;

    public CasillaDePieza(int fila, int columna){
        this.fila = fila;
        this.columna = columna;
        //En vez de crear un método lo implemento directamente
        setFocusPainted(false);
        setBorderPainted(false);
        setOpaque(true);
        setBackground((fila + columna) % 2 == 0 ? new Color(240,217,181) : new Color(181,136,99));
    }

    //Getters
    public int getFila(){return this.fila;}
    public int getColumna(){return this.columna;}

    //Setter
    public void setCasillaDePiezaIcono(ImageIcon img){
        if(img == null){
            setIcon(null);
            return;
        }
        //Escalamos la imagen para que coincida con el botón
        Image imgEscalada = img.getImage().getScaledInstance(60,60, Image.SCALE_SMOOTH);
        setIcon(new ImageIcon(imgEscalada));
    }

}
