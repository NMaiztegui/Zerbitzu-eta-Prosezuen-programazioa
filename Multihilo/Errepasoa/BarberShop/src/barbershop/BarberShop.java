/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package barbershop;

/**
 *
 * @author maiztegui.naroa
 */
public class BarberShop {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        Shop tienda = new Shop();

        Thread Bt = new Thread(new Barber(tienda));
        Bt.start();

        for (int i = 0; i < 18; i++) {
            Thread Ct = new Thread(new Client(tienda,i));
            Ct.start();
            try {

                Thread.sleep(500);

            } catch (InterruptedException e) {
            }
        }

    }

}
