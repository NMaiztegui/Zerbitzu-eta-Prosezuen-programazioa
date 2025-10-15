/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package multihilomonitors;

/**
 *
 * @author maiztegui.naroa
 */
public class prueba {
    public static void main(String[] args) {
        Counter counter = new Counter();
        // Create two threads that simultaneously increment the counter
        Thread thread1 = new Thread(new IncrementTask(counter));
        Thread thread2 = new Thread(new IncrementTask(counter));
        // Start the threads
        thread1.start();
        thread2.start();
        try {
            thread1.join();// Wait for thread1 to finish
            thread2.join();// Wait for thread2 to finish
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        // Display the final counter value
        System.out.println("Counter: " + counter.getCount());
    }
}

class Counter {
    private int count = 0;

    public void increment() {
        count++;
    }
    public int getCount() {
        return count;
    }
}

class IncrementTask implements Runnable {
    private Counter counter;

    public IncrementTask(Counter counter) {
        this.counter = counter;
    }
    @Override
    public void run() {
        for (int i = 0; i < 10000; i++) {
            counter.increment();
        }
    }
}
