/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package multihilomonitorszuzenduta;

/**
 *
 * @author maiztegui.naroa
 */
public class SharedSumTotal {
    long totalsum=0;
    
    synchronized void sumTotal(long num){
        totalsum+=num;
    }
    
     public long  getSum(){
        return totalsum;
    }
    
}
