/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package areto.naroamaiztegui;

import java.util.Random;

/**
 *
 * @author maiztegui.naroa
 */
public class Grups implements Runnable {

    Mesa mesa;
    int id;
    Random r=new Random();

    public Grups(Mesa mesa, int id) {
        this.mesa = mesa;
        this.id = id;
    }

    @Override
    public void run() {
        int jokuAukera = r.nextInt(2);
        System.out.println(jokuAukera);

        mesa.juego(jokuAukera, id);
       
        try {
            Thread.sleep((int) Math.random() * 20);
        } catch (InterruptedException ex) {
            System.getLogger(Grups.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }

    }

}
