/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package parkinggarage;

import java.util.Random;
import java.util.concurrent.Semaphore;

/**
 *
 * @author maiztegui.naroa
 */
public class Garaje {

    // control de acceso de coches que pueden entrar
    Semaphore aparkar = new Semaphore(10);

    int plazaKop = 10;
    Random random = new Random();

    public void aparkar() {
       

        try {

            aparkar.acquire(1);// intentar coger un permiso

            if (plazaKop > 0) {
                //alguien ha cogido una plaza
                plazaKop--;
                System.out.println("Un coche ha aparcado, quedan " + plazaKop + " plazas libres");
                Thread.sleep((random.nextInt(4) + 1) * 1000); // Se queda aparkado un tiempo random
                aparkar.release();//Suelta el permiso
                plazaKop++; // librar una plaza
                System.out.println("Un coche ha salido, quedan " + plazaKop + " plazas libres");
            } else {
                System.out.println("No hay espacio para aparcar");
                

            }

        } catch (InterruptedException e) {
            System.out.println("Error:" + e);
        }
    }

    

}
