/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package producer.consumermonitors;

/**
 *
 * @author maiztegui.naroa
 */
public class ProducerConsumerMonitors {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
     
        StoreStock s = new StoreStock (10);
        Producer p = new Producer(s);
        Consumer c = new Consumer(s);
            p.start();
            c.start();
        
    
    }
    
}
