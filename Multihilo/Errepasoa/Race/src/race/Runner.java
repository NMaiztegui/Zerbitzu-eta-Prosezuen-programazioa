/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package race;

import java.util.concurrent.CountDownLatch;

/**
 *
 * @author maiztegui.naroa
 */
public class Runner  implements Runnable {
     private int id;
    private CountDownLatch startSignal;
    private Carrera race; // para declarar ganador

    public Runner(int id, CountDownLatch startSignal, Carrera race) {
        this.id = id;
        this.startSignal = startSignal;
        this.race = race;
    }

    @Override
    public void run() {
        try {
            // 1. Esperar al árbitro
            startSignal.await();

            long start = System.currentTimeMillis();

            // 2. Correr un tiempo aleatorio (entre 0 y 2000 ms)
            int runTime = (int)(Math.random() * 2000);
            Thread.sleep(runTime);

            long end = System.currentTimeMillis();
            long total = end - start;

            System.out.println("Corredor " + id + " llegó en " + total + " ms");

            // 3. Intentar ganar la carrera
            race.tryToWin(id, total);

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
