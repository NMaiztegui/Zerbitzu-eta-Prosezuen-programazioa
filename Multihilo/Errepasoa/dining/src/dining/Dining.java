/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dining;

/**
 *
 * @author maiztegui.naroa
 */
public class Dining {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws InterruptedException {
        // TODO code application logic here
        Mesa mesa = new Mesa();
        
        //5 filosofos
        filosofos [] filososfoList = new filosofos[5];
        
        Thread[] hilos = new Thread[5];

        for (int i = 0; i < filososfoList.length; i++) {
            filososfoList[i] = new filosofos(i, mesa);
            hilos[i] = new Thread(filososfoList[i]);
            hilos[i].start();
        }
        
        //a rrglar esto, cuando pase un tiempo quiero que dejen
        // Esperar 20 segundos
        Thread.sleep(20000);

       

        // Interrumpir todos los filósofos
        for (Thread t : hilos) {
            t.interrupt();
        }
        for (Thread t : hilos) {
            t.join();
        }
        
       
    }
    
}
