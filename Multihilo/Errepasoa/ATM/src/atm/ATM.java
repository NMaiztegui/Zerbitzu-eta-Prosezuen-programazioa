/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package atm;

/**
 *
 * @author maiztegui.naroa
 */
public class ATM {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Account myAccount = new Account();
        
        
        Deposit dep = new Deposit(myAccount);
        Withdrawal with = new Withdrawal(myAccount);
        
        Thread tDep = new Thread (dep);
        Thread tWith = new Thread (with);
        
        tDep.start();
        tWith.start();
        
        
    }
    
}
