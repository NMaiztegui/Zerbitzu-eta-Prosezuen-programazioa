/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package circularbuffer;

/**
 *
 * @author maiztegui.naroa
 */
public class Buffer {
    
    private int[] buffer; // buffer circular
    private int size ; // tamaño del buffer
    
    private int head; // posicion del consumidor
    private int tail; // posicion del producer
    private int count; // cuantos elementos hay actualmente dentro
    
    public Buffer (int size)
    {
    
    }
    
}
