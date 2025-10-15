/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package multihiloproduceconsumer;

/**
 *
 * @author maiztegui.naroa
 */
//Create a program, producer-consumer with monitors where there will be 2 producers and 3 consumers.
public class MultihiloProduceConsumer {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        StockStore s = new StockStore (10);
        Producer p1 = new Producer(s);
        Producer p2 = new Producer(s);
        Consumer c1 = new Consumer(s);
        Consumer c2 = new Consumer(s);
        Consumer c3 = new Consumer(s);
       
             
            p1.start();
            p2.start();
            c1.start();
            c2.start();
            c3.start();
         
        
    }
    
    public static  class StockStore {
        private char store[];
        private int next;

        // Flags about store situation
        private boolean isFull;
        private boolean isEmpty;

        public StockStore(int lenght) {
            store = new char[lenght];
            next= 0;
            isFull= false;
            isEmpty= true;
        }

        // Method to consume characters from the buffer
        public synchronized char consume() {
            // Cannot consume if the buffer is empty
            while (isEmpty == true) {
                try {
                    wait();
                } catch (InterruptedException e) { }
            }
            // Decrement the count, as a character is being consumed
            next--;
            // Check if the last character has been removed
            if (next == 0) {
                isEmpty = true;
            }
            // The store cannot be full because we just consumed
            isFull = false;
            notifyAll();

            // Return the character to the consuming thread
            return (store[next]);
        }

        // Method to add characters to the store
        public synchronized void produce(char c) {
            // Wait until there is space for another character
            while (isFull == true) {
                try {
                    wait();
                } catch (InterruptedException e) { }
            }
            // Add a character at the next available position
            store[next] = c;
            // Move to the next available position
            next++;
            isEmpty = false;
            // Check if the buffer is full
            if (next == this.store.length) {
                isFull = true;
            }
            isEmpty = false;
            notifyAll();
        }
    }
    
    public static class Consumer extends Thread {
        private StockStore store;

        public Consumer(StockStore store) {
            this.store= store;
        }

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
    public static class Producer extends Thread {
        private StockStore store;
        private final String words= "abcdefghijklmnopqrstuvxyz";

        public Producer(StockStore store) {
            this.store= store;
        }

        public void run() {
            while (true) {
                // Get randomly words
                char c = words.charAt((int) (Math.random() * words.length()));
                // Produce
                store.produce(c);
                System.out.println("Char added to " + c + " store");
                try {
                    // wait between 0 and 4 seconds 
                    sleep((int) (Math.random() * 4000));
                } catch (InterruptedException e) { }
            }
        }
    }
    
}
