/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package errepasoariketa1;

/**
 *
 * @author maiztegui.naroa
 */
public class Counter {
    // recurso compartido
    public int count = 0;
    
    // metodo que va a incrementar el contador
    public synchronized void increment()
    {
        count ++; 
    }
    
    public int getCount(){
        return count;
    }
}
