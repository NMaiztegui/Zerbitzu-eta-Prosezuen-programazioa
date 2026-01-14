/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package azterketazuzenduta;

/**
 *
 * @author maiztegui.naroa
 */
public class AzterketaZuzenduta {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        GameRoom gr = new GameRoom(15);

        int XAKE_NUM = 10, MUS_NUM = 10;

        Thread[] xakeHariak = new Thread[XAKE_NUM];
        Thread[] musHariak = new Thread[MUS_NUM];
        
        System.out.println("Programa hastera doa eta GameRoom aretoa hastera doa");

        // hariak sortu
        for (int i = 0; i < XAKE_NUM; i++) {
            // id 1-10 xake taldeak izango dira, id 11-20 mus taldeak izango dira
            Thread Tx = new Thread(new XakeTaldea(gr, i+1));
            Thread Tm = new Thread(new MusTaldea(gr, i+11));
            // hariak gorde
            xakeHariak[i] = Tx;
            musHariak[i] = Tm;

        }
        // hariak hai
        for (int i = 0; i < XAKE_NUM; i++) {
            xakeHariak[i].start();
            musHariak[i].start();
        }
        
        
        // hariak bukatu itxaron
        for (int i = 0; i < XAKE_NUM; i++) {
            try {
                xakeHariak[i].join();
                musHariak[i].join();
            } catch (InterruptedException ex) {
                System.getLogger(AzterketaZuzenduta.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
            
        }
        System.out.println("GamerRoom aretoa ixtera doa");
    }

}
