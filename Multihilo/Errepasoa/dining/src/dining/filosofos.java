/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dining;

/**
 *
 * @author maiztegui.naroa
 */
public class filosofos implements Runnable{
    
     int filoId;
     Mesa mesa;
    
    public filosofos(int filoId, Mesa mesa){
        this.filoId=filoId;
        this.mesa=mesa;
    }
    
    
    
    @Override
    public void run() {
         System.out.println("Filosofo " + filoId + " esta pensando...");
        while(true){
            // todos empiezan pensando
            try {
               
                Thread.sleep((int) (Math.random() * 3000));

                mesa.cogerPalillos(filoId);

                
                Thread.sleep((int) (Math.random() * 2000));

                mesa.dejarPalillos(filoId);

            } catch (InterruptedException e) {
                System.out.println("Error:"+e);
            }
            
        }
       
    }
    
}
