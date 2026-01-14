/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package atmsemaphore;

/**
 *
 * @author maiztegui.naroa
 */
public class UserAccount implements Runnable {

    MyAccount cuenta;
    int ateraKop;
    int sartuKop;
    int user;

    public UserAccount(MyAccount cuenta,int erabiltzaile) {
        this.cuenta = cuenta;
        this.user= erabiltzaile;
    }

    @Override
    public void run() {
        while (true) {
            try {
                int zerEgin = (int) (Math.random() * 2);// 0=sartu 1 = atera
                ateraKop = (int) (Math.random() * 300);
                sartuKop = (int) (Math.random() * 400);

                if (zerEgin == 0) {
                   
                    System.out.println(user+" Está en la cuenta");
                    cuenta.meter(sartuKop);
                    
                } else {
                    System.out.println(user+" Está en la cuenta");
                    cuenta.sacar(ateraKop);
                    
                }

                Thread.sleep(5000);

            } catch (InterruptedException e) {
            }
        }
    }
}
