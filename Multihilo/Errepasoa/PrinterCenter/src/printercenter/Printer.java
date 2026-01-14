/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package printercenter;

import java.util.concurrent.Semaphore;

/**
 *
 * @author maiztegui.naroa
 */
public class Printer {

    private int numImpresoras;
    private int estadoImpresoras[];
     int impresoraId ; 

    private final Semaphore impresorasLibres;
    private final Semaphore accesEstado;

    public Printer(int num) {
        this.numImpresoras = num;
        estadoImpresoras = new int[num];
        impresorasLibres = new Semaphore(num);
        accesEstado = new Semaphore(1);
        // inicializamos todas impresoras libres (0)
        for (int i = 0; i < numImpresoras; i++) {
            estadoImpresoras[i] = 0;
        }

    }

    public void conseguirImpresora(int id) {

        try {
            // Esperar hasta que haya impresora libre (bloquea si no)
            impresorasLibres.acquire();
            accesEstado.acquire();
             // variable local para evitar problemas concurrentes

            //asignar a l imprsora que es esté libre = 1
            for (int i = 0; i < numImpresoras; i++) {
                if (estadoImpresoras[i] == 0) {
                    estadoImpresoras[i] = 1; // marcar impresora como ocupada
                    impresoraId = i; // lo queremos para luego mandar un mensage diciendo que impresora está usando
                    break; // una vez que encuentre un impresoar libre que no siga metiendo más
                }
            }
            accesEstado.release();
            

            imprimir(impresoraId, id); // id de inpresora y id del user
            impresorasLibres.release();
        } catch (InterruptedException e) {

        }
    }

    public void imprimir(int inpreId, int userId) throws InterruptedException {
        System.out.println("User " + userId + " imprimiendo en impresora: " + inpreId);
        System.out.println("Imprimiendo...");
        Thread.sleep(5 * 1000L); // hace la acción
        System.out.println("Inpresora " + inpreId + " terminada!");

        accesEstado.acquire();
        estadoImpresoras[inpreId] = 0;
        accesEstado.release();

    }
}
