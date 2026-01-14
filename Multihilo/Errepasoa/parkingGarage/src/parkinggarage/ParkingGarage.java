/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package parkinggarage;

/**
 *
 * @author maiztegui.naroa
 */
public class ParkingGarage {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        Garaje garajea = new Garaje();

        for (int i = 0; i < 14; i++) {
            /* Coche coche = new Coche (garaje);
            Thread t = new Thread (coche);*/

            Thread t = new Thread(new Coche(garajea));
            t.start();

            try {

                Thread.sleep(500);
                
            } catch (InterruptedException e) {
            }
        }
    }

}
