/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package azterketazuzenduta;

/**
 *
 * @author maiztegui.naroa
 */
public class MusTaldea implements Runnable {

    GameRoom gr;
    int id;

    public MusTaldea(GameRoom gameroom, int id) {
        this.gr = gameroom;
        this.id = id;
    }

    @Override
    public void run() {

        try {
            // sartu random
            Thread.sleep((int) (Math.random() * 3000));
            // eseri
            // taldearen 2  eta 4 pertsona 
            gr.eseri(id, 2);

            // itxaron x segundu 
            Thread.sleep((int) (Math.random() * 5000));
            gr.irten(id, 2);
        } catch (InterruptedException ex) {
            System.getLogger(XakeTaldea.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }

    }
}
