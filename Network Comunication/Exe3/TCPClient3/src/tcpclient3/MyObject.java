/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tcpclient3;

import java.io.Serializable;

/**
 *
 * @author maiztegui.naroa
 */
public class MyObject implements Serializable {
    
    public String name;
    
    public int age;
    
    public MyObject(String izena, int adina){
        this.name= izena;
        this.age = adina;
                
        
    }
    
    public int getAge()
    {
        return age;
    }
    
    public String getName()
    {
        return name;
    }
    
    
}
