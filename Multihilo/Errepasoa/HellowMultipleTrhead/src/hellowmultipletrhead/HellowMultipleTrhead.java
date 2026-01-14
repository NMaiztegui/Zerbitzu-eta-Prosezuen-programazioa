/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hellowmultipletrhead;

/**
 *
 * @author maiztegui.naroa
 */

/*Level: Basic
Goal: Practice thread creation and execution.
Description:
Create a program that starts N threads.
Each thread prints a message like:

“I am thread X and I’m running.”
Use synchronization to prevent message interleaving in the console.
*/

public class HellowMultipleTrhead {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
       Message message = new Message();
       int times = (int)(Math.random()*100);
       
       for (int i=0; i<times; i++)
       {
           MessageThread myMessage = new MessageThread(message,i);
           Thread thread = new Thread (myMessage);
           
           thread.start();
           try{
               thread.join();
           
           }catch(InterruptedException e) {
             System.out.println("Error:"+e);
           }
        }
       
       
    }
    
}
