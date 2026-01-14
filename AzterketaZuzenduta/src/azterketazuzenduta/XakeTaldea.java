/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package azterketazuzenduta;

/**
 *
 * @author maiztegui.naroa
 */
public class XakeTaldea implements Runnable {

    GameRoom gr;
    int id;

    public XakeTaldea(GameRoom gameroom, int id) {
        this.gr = gameroom;
        this.id = id;
    }

    @Override
    public void run() {

        try {
            // sartu random
            Thread.sleep((int) (Math.random() * 3000));
            // eseri
            // taldearen 1  eta 2 pertsona 
            gr.eseri(id, 1);

            // itxaron x segundu 
            Thread.sleep((int) (Math.random() * 5000));
            gr.irten(id, 1);
        } catch (InterruptedException ex) {
            System.getLogger(XakeTaldea.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }

    }

}
