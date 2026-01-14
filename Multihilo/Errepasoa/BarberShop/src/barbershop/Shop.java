/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package barbershop;

import static java.lang.Math.random;
import java.util.Random;

import java.util.concurrent.Semaphore;

/**
 *
 * @author maiztegui.naroa
 */
public class Shop {
// sillas que hay
    private int numSillas = 7;
    private int gEsperando =0;
    
    Random random = new Random();
    
    private final Semaphore sillasDisponibles = new Semaphore(numSillas);
    // el programa empieza sin clientes esperando
    private final Semaphore clienteEsperando = new Semaphore (0);
    // cuantas notificaciones de llegadas de clientes tiene el barbero
    private final Semaphore llamadaBarbero = new Semaphore (0);
    //cuantos clientes pueden notificar a la vez que han llegado 
    private final Semaphore accesoWaiting = new Semaphore (1);
    
    // pedir id del cliente para poder usar en los mensajes
    public void enterClient(int id)
    {
        if(!sillasDisponibles.tryAcquire()) // si no hay sillas disponibles el cliente se va
        {
            System.out.println("No hay sillas disponibles, el cliente se marcha");
            return;
        }
        // habían sillas disponibles el cliente se va a sentar
        
        try
        {
            accesoWaiting.acquire();
            gEsperando ++;
            System.out.println("Cliente "+id+" se ha sentado. Gente esperando: "+gEsperando);
            accesoWaiting.release();
            
            // avisar al barbero que hay un cliente esperando
            clienteEsperando.release();
            
            // el barbero llama a una de las personas esperand0
            llamadaBarbero.acquire();
            
            // para imprimir que a x cliente se le está cortando el pelo
            getCorte(id);
            
        }catch (InterruptedException e){
            System.out.println("Error: "+e);
        }
        finally
        {  
            sillasDisponibles.release();
        }
    }
    
    public void trabajar()
    {
        try
        {
            // compruba si hay clientes , si no hay cliente el barbero sigue durmiendo
            clienteEsperando.acquire();// -1 cliente esperando dentro del semaforo
            
            accesoWaiting.acquire();
            gEsperando --;
            System.out.println("El barbero ha llamdo a un cliente.");
            accesoWaiting.release();
            
            llamadaBarbero.release();// el barbero da permiso de llamar a un cliente
            
            //acción de cortar el pelo
            cortarPelo();
            
            
        }catch (InterruptedException e){
            System.out.println("Error: "+e);
        }
    
    }
    
    public void cortarPelo() throws InterruptedException
    {
         int d = random.nextInt(5) + 1;
        System.out.println("Barbero: cortando (tarda " + d + "s)");
        Thread.sleep(d * 1000L);
        System.out.println("Barbero: ha terminado un corte.");
    }
    
    public void getCorte(int id)
    {
        System.out.println("Cliente "+id+ " se está cortando el pelo");
    }
   

}
