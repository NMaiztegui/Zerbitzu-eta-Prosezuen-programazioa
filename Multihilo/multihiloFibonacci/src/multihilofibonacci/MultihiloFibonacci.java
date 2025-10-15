/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package multihilofibonacci;

/**
 *
 * @author maiztegui.naroa
 */
class Fibonacci extends Thread{
    private int N;
    
    public Fibonacci ( int n){
        this.N = n ;
    } 
    @Override 
    public void run(){
        // primeros números de fibonacci
        int a = 1, b=1;
        //imprime los primeros dos números
        System.out.println(a +" "+b+" ");
        for (int i = 3; i <= N; i++){
            int c = a+b;
            System.out.println(c+" ");
            a=b;
            b=c;
        }  
    }
}
public class MultihiloFibonacci  {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         int N=10;
         Fibonacci tread = new Fibonacci (N);
         tread.start();
    }
    
}
