/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package printercenter;

/**
 *
 * @author maiztegui.naroa
 */
public class User implements Runnable {
    
    Printer impresora;
    private int iduser;
    
    public User (Printer printer, int id)
    {
        this.impresora = printer;
        this.iduser = id;
    }
    
    @Override
    public void run()
    {
        impresora.conseguirImpresora(iduser);
    
    }
}
