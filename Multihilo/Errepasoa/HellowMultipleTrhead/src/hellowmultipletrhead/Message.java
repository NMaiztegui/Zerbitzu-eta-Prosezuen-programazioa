/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hellowmultipletrhead;

/**
 *
 * @author maiztegui.naroa
 */
public class Message {
    
    public int mesaNumber = 0;
    
    
    public synchronized void returnmeesage(int mesaNumber)
    {
        System.out.println("I am thread "+ mesaNumber +" and I’m running.");
          
    }
    
}
