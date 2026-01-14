/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package producer.consumermonitors;

/**
 *
 * @author maiztegui.naroa
 */
public class StoreStock {
    
    private char store[];
    private int next;
    
    // store situation
    private boolean isFull;
    private boolean isEmpty;
    
    // contructor para iniciar el stock 
    public StoreStock(int lenght)
    {
        store = new char[lenght];
        next = 0;
        isFull= false;
        isEmpty = true;
    }
    
    // metodo para consumir caracteres del buffer
    public synchronized char consume()
    {
        // no se puede consumir si el buffer está vacio  (no hay nada del que consumir) 
        while (isEmpty == true)
        {
              try {
                wait();
            } catch (InterruptedException e) {System.out.println("Error: "+e); }
        }
        
        // decrement el contador, el buffer  está siendo consumido 
        next--;
        // comprobar si el último caractere ha sido removido
        if (next== 0)
        {
            isEmpty=true;
        }
        // The store cannot be full because we just consumed
        isFull = false;
        notifyAll();
 
        // Return the character to the consuming thread
        System.out.println("Gettin letter from "+ store[next]);
        return (store[next]);
    } 
    // Method to add characters to the store
    public synchronized void produce(char c) {
        // Wait until there is space for another character
        while (isFull == true) {
            try {
                wait();
            } catch (InterruptedException e) { }
        }
        // Add a character at the next available position
        store[next] = c;
        // Move to the next available position
        next++;
        isEmpty = false;
        // Check if the buffer is full
        if (next == this.store.length) {
            isFull = true;
        }
        isEmpty = false;
        notifyAll();
    }
    
    
}
    