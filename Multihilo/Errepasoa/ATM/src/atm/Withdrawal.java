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
public class Withdrawal implements Runnable{
    // sacra dinero de la cuenta
    private Account myAccount;
    
    public Withdrawal(Account account)
    {
        this.myAccount = account;
      
    }
    
     @Override
    public void run()
    {
        while(true)
        {
         int amount = (int)(Math.random() * 300); // nuevo valor cada vez
         myAccount.withdrawal(amount);
         try {
                // wait between 0 and 4 seconds 
                sleep((int) (Math.random() * 4000));
            } catch (InterruptedException e) { }
        
        }
        
        
    }
    
}
