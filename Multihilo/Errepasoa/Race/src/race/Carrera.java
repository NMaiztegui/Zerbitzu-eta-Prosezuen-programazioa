/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package race;

/**
 *
 * @author maiztegui.naroa
 */
public class Carrera {
    private boolean winnerDeclared = false;
    private int winnerId = -1;
    private long winnerTime = Long.MAX_VALUE;

    // Usamos synchronized para que solo un hilo pueda ganar
    public synchronized void tryToWin(int id, long time) {
        if (!winnerDeclared) {
            winnerDeclared = true;
            winnerId = id;
            winnerTime = time;

            System.out.println("🏆 El corredor " + id + " ES EL GANADOR! (" + time + " ms)");
        }
    }

    public int getWinnerId() {
        return winnerId;
    }
}
