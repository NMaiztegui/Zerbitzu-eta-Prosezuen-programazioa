/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package areto.naroamaiztegui;

import java.util.concurrent.Semaphore;

/**
 *
 * @author maiztegui.naroa
 */
public class Mesa {

    private int sillas[] = new int[30];
    private int cant = 30;

    private final Semaphore accesSillas = new Semaphore(1);
    private final Semaphore chesGrups = new Semaphore(10); // grupos de agedrez que pueden entrar al día
    private final Semaphore musGrups = new Semaphore(10);
    private final Semaphore freeSillas = new Semaphore(cant);

    public Mesa() {
        for (int i = 0; i < cant; i++) {
            sillas[i] = 0; // 0= libre 1 ocupado
        }

    }

    public void juego(int juegoId, int grupId) {
        if (juegoId == 1) {
            System.out.println("Bi pertsonetako talde, ajedrez-ra jokatu nahi");
            ajedrez(grupId);
        } else if (juegoId == 0) {
            System.out.println("Lau pertsonetako talde, mus-ra jokatu nahi");
            mus(grupId);
        }

    }

    public void ajedrez(int grupId) {
        int sillaJugador1;
        int sillaJugador2;

        if (!freeSillas.tryAcquire(2)) {
            // no quendan sillas
            return;
        } else if (!chesGrups.tryAcquire()) {// si ya se ha dado el cupo de grupos de ajedrez del día
            return;
        }

        try {
            if (cant >= 2) {
                for (int i = 0; i < sillas.length; i++) {
                    if (sillas[i] == 0 && sillas[i + 15] == 0) // la dos sillas de en frente
                    {
                        accesSillas.acquire();
                        cant -= 2;
                        // ocupar sillas
                        sillas[i] = 1;
                        sillas[i + 15] = 1;
                        sillaJugador1 = i;
                        sillaJugador2 = i + 15;
                        accesSillas.release();

                        System.out.println("Sillas:" + sillaJugador1 + "y " + sillaJugador2 + " estan ocupadas por Grupo " + grupId);

                        break;

                    } else {

                    }

                }

            } else {
                freeSillas.release(2);
            }

            System.out.println("Grupo " + grupId + " Jugando al ajedrez");

            Thread.sleep((int) Math.random() * 20);// juagr tiempo aleatorio

            System.out.println(grupId + " ha terminado de juagar");

            accesSillas.acquire();
            cant += 2;
            accesSillas.release();

        } catch (InterruptedException e) {
        } finally {
            freeSillas.release(2);
        }

    }

    public void mus(int grupId) {

        int sillaJugador1, sillaJugador2, sillaJugador3, sillaJugador4;

        if (!freeSillas.tryAcquire(4)) {
            // no quendan sillas
            return;
        } else if (!chesGrups.tryAcquire()) {// si ya se ha dado el cupo de grupos de ajedrez del día
            return;
        }

        try {
            if (cant >= 4) {
                for (int i = 0; i < sillas.length; i++) {
                    if (sillas[i] == 0 && sillas[i + 15] == 0 && sillas[i + 1] == 0 && sillas[i + 16] == 0) // la dos sillas de en frente y al lado
                    {
                        accesSillas.acquire();
                        cant -= 4;
                        // ocupar sillas
                        sillas[i] = 1;
                        sillas[i + 15] = 1;
                        sillas[i + 1] = 1;
                        sillas[i + 16] = 1;

                        sillaJugador1 = i;
                        sillaJugador2 = i + 15;
                        sillaJugador3 = i + i;
                        sillaJugador4 = i + 16;
                        accesSillas.release();

                        System.out.println("Sillas:" + sillaJugador1 + ", " + sillaJugador2 + "," + sillaJugador3 + ", " + sillaJugador4 + " estan ocupadas por Grupo " + grupId);

                        break;

                    } else {

                    }

                }

            } else {
                freeSillas.release(2);
            }

            System.out.println("Grupo " + grupId + " Jugando al mus");

            Thread.sleep((int) Math.random() * 20);// juagr tiempo aleatorio

            System.out.println(grupId + " ha terminado de juagar");

            accesSillas.acquire();
            cant += 4;
            accesSillas.release();

        } catch (InterruptedException e) {
        } finally {
            freeSillas.release(4);
        }

    }

}
