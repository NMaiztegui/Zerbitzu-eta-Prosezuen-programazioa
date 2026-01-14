/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package errepasoariketa1;

/**
 *
 * @author maiztegui.naroa
 */
public class CounterThread  implements Runnable{
    
    private Counter counter;
    
    private int incrementedTimes;
    
    public CounterThread(Counter count, int times)
    {
        this.counter = count;
        this. incrementedTimes = times;
        
    }
    
    @Override
    public void run()
    {
         for (int i=0; i< incrementedTimes; i++)
        {
            counter.increment();
        }
    }
   
}
