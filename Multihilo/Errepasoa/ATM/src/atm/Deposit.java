/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package atm;

import static java.lang.Thread.sleep;

/**
 *
 * @author maiztegui.naroa
 */
public class Deposit implements Runnable{
    // meter dinero
    private Account myAccount;
    
    public Deposit(Account account)
    {
        this.myAccount = account;
    }
    
    @Override
    public void run()
    {
        while(true)
        {
            int amount = (int)(Math.random() * 400); // nuevo valor cada vez
            myAccount.deposit(amount);
             try {
                // wait between 0 and 4 seconds 
                sleep((int) (Math.random() * 4000));
            } catch (InterruptedException e) { }
        }
      
    }
    
}
