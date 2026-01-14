/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dining;

/**
 *
 * @author maiztegui.naroa
 */
public class Mesa {
   
    public boolean [] palillos = new boolean [5];
    
    public Mesa() {
        for (int i = 0; i < 5; i++) {
            palillos[i] = true;
        }
    }
    // set all chopstik available
    
    
    // devolver el id del palillo a recoger por filosofo
    // pasar el id / numero el filsosofo que está intentando comer
    public int palilloIzq(int id){
        return id == 0 ? palillos.length -1 : id -1;
    }
    
    public int palilloDe(int id){
        return id;
    }
    
    public synchronized void cogerPalillos(int filoId) throws InterruptedException {
        while (!palillos[palilloIzq(filoId)] || !palillos[palilloDe(filoId)]) {
            wait();
        }
        palillos[palilloIzq(filoId)] = false;
        palillos[palilloDe(filoId)] = false;
        System.out.println("Filoofo " + filoId + " ha cogido los palillos.");
    }
    
    public synchronized void dejarPalillos(int filoId){
        // librar los palillos
        palillos[palilloIzq(filoId)]= true;
        palillos[palilloDe(filoId)]= true;
        notifyAll();
        System.out.println("Filosofo " + filoId + " ha dejado los palillos.");
    }
      
}
