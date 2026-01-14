/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package parkinggarage;

/**
 *
 * @author maiztegui.naroa
 */
public class Coche implements Runnable {

    public Garaje garaje;

    public Coche(Garaje garaje) {
        this.garaje = garaje;
    }

    @Override
    public void run() {

        garaje.aparkar();

    }

}
