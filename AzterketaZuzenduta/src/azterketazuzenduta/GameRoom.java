/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package azterketazuzenduta;

/**
 *
 * @author maiztegui.naroa
 */
public class GameRoom {

    int aulki_kop;
    int[] aulkiak;

    public GameRoom(int aulki_kop) {
        this.aulki_kop = aulki_kop;
        aulkiak = new int[aulki_kop];
    }

  
    synchronized void eseri(int id, int persKop) throws InterruptedException {
        //xake talde eseri
        if (persKop == 1) {
            while (true) {
                for (int i = 0; i < aulki_kop; i++) {
                    // aulkia libre dagoenean 0 izango da, libre badago nire id-a ipiniko det 
                    if (aulkiak[i] == 0) {
                        aulkiak[i] = id;
                        System.out.println(id+".taldea [Xake] jolastera doa");
                        // exeri dira
                        printEgoera();
                        return;
                    }
                }
                wait();

            }

        }
        // muss talde eseri
        else{
            while (true) {
                // begiratzeko jarraian bi librea dauden 
                for (int i = 0; i < aulki_kop-1; i++) {
                    // aulkia libre dagoenean 0 izango da, libre badago nire id-a ipiniko det 
                    if (aulkiak[i] == 0 && aulkiak[i+1] == 0) {
                        aulkiak[i] = id;
                        aulkiak[i+1] = id;
                        System.out.println(id+".taldea [Mus] jolastera doa");
                        // exeri dira
                        printEgoera();
                        return;
                    }
                }
                wait();

            }
        }

    }
    
     synchronized void irten(int id, int persKop) throws InterruptedException {
         
         for(int i=0; i < aulki_kop; i++)
         {
             if(aulkiak[i]==id)
             {
                 aulkiak[i]=0;
                  
                 
             }
             
         }
         System.out.println(id+".taldea irtetera doa");
         printEgoera();
         notifyAll();
    }

    synchronized void printEgoera() {
        for (int i = 0; i < aulki_kop; i++) {
            if (aulkiak[i] == 0) {
                System.out.print("[]");
            } else {
                System.out.print("[" + aulkiak[i] + "]");
            }
        }
        System.out.println("");
        for (int i = 0; i < aulki_kop; i++) {
            if (aulkiak[i] == 0) {
                System.out.print("[]");
            } else {
                System.out.print("[" + aulkiak[i] + "]");
            }
        }
        
        System.out.println("--------------");
    }

}
