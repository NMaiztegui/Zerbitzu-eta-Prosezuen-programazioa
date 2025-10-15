/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package multihilosemaphore;
import java.util.concurrent.Semaphore;

/**
 *
 * @author maiztegui.naroa
 */

public class MultihiloSemaphore {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      Counter counter = new Counter();

        Thread thread1 = new Thread(new IncrementTask(counter));
        Thread thread2 = new Thread(new IncrementTask(counter));
        Thread thread3 = new Thread(new IncrementTask(counter));
        Thread thread4 = new Thread(new IncrementTask(counter));

        thread1.start();
        thread2.start();
        thread3.start();
        thread4.start();

        try {
            thread1.join();
            thread2.join();
            thread3.join();
            thread4.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Counter: " + counter.getCount());
    }

    static class Counter {
        private int count = 0;
        private final Semaphore semaphore = new Semaphore(1); // le da un permiso de entrar a la vez

        public  void increment() {
            try{
                semaphore.acquire();// bloquea si otro hilo está dentro
                count++;
            }catch(InterruptedException e){
                 e.printStackTrace();
            }finally{
                semaphore.release(); // liberar permiso
            }
        }

        public int getCount() {
            return count;
        }
    }
 static class IncrementTask implements Runnable {
        private Counter counter;

        public IncrementTask(Counter counter) {
            this.counter = counter;
        }

        @Override
        public void run() {
            for (int i = 0; i < 250000; i++) {
                counter.increment();
            }
        }
    }
    
}
