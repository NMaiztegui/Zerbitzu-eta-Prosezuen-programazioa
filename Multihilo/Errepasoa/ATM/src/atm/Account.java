/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package atm;

/**
 *
 * @author maiztegui.naroa
 */
public class Account {
    
    // va a guardarse el dienro aquí
    private int myMoney;
    
    
    
    public Account()
    {
        myMoney =0;
    }
    //sacar dinero de la cuenta
    public synchronized void withdrawal (int amount)
    {
       // mientras NO haya suficiente dinero → esperar
        while (myMoney < amount) {
           System.out.println("No hay suficiente dinero. Voy a pedir un depósito automático...");

        // lanzar un hilo que meta dinero
        new Thread(() -> deposit(amount)).start();
            try {
                wait();
            } catch (InterruptedException e) { }
        }

        // ahora sí hay suficiente dinero
        myMoney -= amount;

        System.out.println("Has sacado " + amount + "€. Nuevo saldo: " + myMoney);

        notifyAll(); // por si algún hilo está esperando
    }
    
    //meter dinero en la cuenta 
    public synchronized void deposit (int amount)
    {
        myMoney += amount;

        System.out.println("Has metido " + amount + "€. Nuevo saldo: " + myMoney);

        notifyAll();
    }

    public synchronized int getBalance() 
    {
        return myMoney;
    }
    
    
}
