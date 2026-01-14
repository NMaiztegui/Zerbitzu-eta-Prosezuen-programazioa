/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package areto.naroamaiztegui;

/**
 *
 * @author maiztegui.naroa
 */
public class AretoNaroaMaiztegui {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Mesa mesa = new Mesa();
        
        // 20 porque son los grupos en total que entran al día
        for(int i=0; i<20;i++)
        {
            Thread gT = new Thread(new Grups(mesa, i));
            gT.start();
        }
    }
    
}
