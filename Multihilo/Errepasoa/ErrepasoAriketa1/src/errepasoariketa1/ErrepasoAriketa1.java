/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package errepasoariketa1;

/**
 *
 * @author maiztegui.naroa
 */

/*
Level: Basic
Goal: Learn basic synchronization.
Description:
Create a class Counter that holds an integer shared among multiple threads.
Start 5 threads that each increment the counter 1,000 times.
Ensure the final result is correct using synchronized blocks or semaphores.
*/
public class ErrepasoAriketa1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Counter counter = new Counter();
        int threadsNumber = 5;
        int incrementedPerThread = 1000;
        
        // sortu hariak
        for (int i = 0; i< threadsNumber; i ++)
        {
            CounterThread countThread = new CounterThread (counter,incrementedPerThread);
            Thread thread = new Thread(countThread);
            
           thread.start();
           
           try{
               thread.join();
           
           }catch(InterruptedException e) {
             System.out.println("Error:"+e);
           }
        }
        
        System.out.println("Final count: "+counter.getCount());
         
        
    }
    
}
