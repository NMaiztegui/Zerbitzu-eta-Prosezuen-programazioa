/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package atmsemaphore;

/**
 *
 * @author maiztegui.naroa
 */
public class AtmSemaphore {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        MyAccount account = new MyAccount();
        int ai=1, am=2, se=3;
        
        
        
        
        Thread aita = new Thread(new UserAccount(account,ai));
        Thread ama = new Thread(new UserAccount(account,am));
        Thread semea = new Thread(new UserAccount(account,se));
        
        aita.start();
        ama.start();
        semea.start();
    }
    
}
