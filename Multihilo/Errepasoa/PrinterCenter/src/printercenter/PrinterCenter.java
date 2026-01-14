/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package printercenter;

/**
 *
 * @author maiztegui.naroa
 */
public class PrinterCenter {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Printer impresora = new Printer(10);
        
        for(int i=0; i<16; i++)
        {
            Thread uT = new Thread(new User(impresora, i));
            uT.start();
           
        }
        
        
    }
    
}
