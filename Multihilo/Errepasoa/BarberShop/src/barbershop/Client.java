/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package barbershop;

/**
 *
 * @author maiztegui.naroa
 */
public class Client implements Runnable{
    private Shop tienda;
    public int id;
    
    public Client (Shop shop, int clientId)
    {
        this.tienda = shop;
        this.id = clientId;
    }
    
    @Override 
    public void run()
    {
       
            tienda.enterClient(id);
        
    }
    
}
