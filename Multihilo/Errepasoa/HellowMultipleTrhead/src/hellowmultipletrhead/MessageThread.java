/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hellowmultipletrhead;

/**
 *
 * @author maiztegui.naroa
 */
public class MessageThread  implements Runnable {
    
    private Message message;
    private int times;
    
    public MessageThread (Message message, int times){
        this.message = message;
        this.times = times;
    }
    
    @Override
    public void run()
    {
        
            message.returnmeesage(times);
        
    }
    
}
