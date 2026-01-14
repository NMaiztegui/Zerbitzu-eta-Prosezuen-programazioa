/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package race;

import java.util.concurrent.CountDownLatch;

/**
 *
 * @author maiztegui.naroa
 */
public class Race {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws InterruptedException {
        // TODO code application logic here
        
        int numRunners = 5;

        CountDownLatch startSignal = new CountDownLatch(1); // árbitro
        Carrera race = new Carrera();

        Thread[] threads = new Thread[numRunners];

        System.out.println("Preparando la carrera...");

        // Crear corredores
        for (int i = 0; i < numRunners; i++) {
            threads[i] = new Thread(new Runner(i + 1, startSignal, race));
            threads[i].start();
        }

        Thread.sleep(1000); // pequeña pausa antes de iniciar

        System.out.println("LISTOS...");
        Thread.sleep(1000);
        System.out.println("YA!!");

        // El árbitro da la salida
        startSignal.countDown();

        // Esperar a que todos terminen
        for (Thread t : threads) {
            t.join();
        }

        System.out.println("\n🏁 Carrera terminada!");
        System.out.println("Ganador: Corredor " + race.getWinnerId());
    
    }
    
}
