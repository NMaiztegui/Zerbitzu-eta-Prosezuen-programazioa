/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package producer.consumermonitors;

/**
 *
 * @author maiztegui.naroa
 */
public class Consumer extends Thread{
    
    private StoreStock store;
    
    public Consumer(StoreStock store) {
        this.store= store;
    }
    
    @Override
    public void run() {
        while (true) {
            // Consume
            char c= store.consume();
            System.out.println("Get character " + c + " from store");
            try {
                // wait between 0 and 4 seconds 
                sleep((int) (Math.random() * 4000));
            } catch (InterruptedException e) { }
        }
    }
}

