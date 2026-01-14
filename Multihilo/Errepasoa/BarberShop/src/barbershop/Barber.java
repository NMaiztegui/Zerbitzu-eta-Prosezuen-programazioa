/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package barbershop;

/**
 *
 * @author maiztegui.naroa
 */
public class Barber implements Runnable {

    Shop tienda;

    public Barber(Shop shop) {
        this.tienda = shop;
    }

    @Override
    public void run() {
        while (true) {
            
                tienda.trabajar();
            
        }

    }

}
