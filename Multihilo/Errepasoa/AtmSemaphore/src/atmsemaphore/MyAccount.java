/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package atmsemaphore;

import java.util.concurrent.Semaphore;

/**
 *
 * @author maiztegui.naroa
 */
public class MyAccount {
    
    private int accountMoney;
    private final Semaphore account = new Semaphore(1); // solo un hilo a la vez
    private final Semaphore changeAcces = new Semaphore(1); // 
    
    public MyAccount( )
    {
        this.accountMoney=100; // empezar la cuenta con 100 €
    }
    
    public void sacar(int amount)
    {
        if(!account.tryAcquire())
        {
            System.out.println("Alguien está dentro de la cuenta, espera...");
        }
        try
        {
            if(amount>accountMoney)
            {
                System.out.println("No hay suficiente salgo para retirar");
                return;
            }
            changeAcces.acquire();
            accountMoney -= amount; // restarle la cantidad nuev
            System.out.println("Has sacado: "+ amount+ " Dinero en la cuenta: "+accountMoney);
            changeAcces.release();
            
            account.release();// dar permiso para que otra persona pueda entrar en la cuenta
        }catch(InterruptedException e){}
    }
    
    public void meter (int amount)
    {
        if(!account.tryAcquire())
        {
            System.out.println("Alguien está dentro de la cuenta, espera...");
        }
        try
        {
           
            changeAcces.acquire();
            accountMoney += amount; // sumarle la cantidad nuev
            System.out.println("Has metido: "+ amount+ " Dinero en la cuenta: "+accountMoney);
            changeAcces.release();
            
            account.release();// dar permiso para que otra persona pueda entrar en la cuenta
        }catch(InterruptedException e){}
    }
}
