/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package suportservice;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

/**
 *
 * @author maiztegui.naroa
 */
public class SuportService {

    /**
     * @param args the command line arguments The server can handle multiple
     * clients simultaneously. Each client will be provided with a list of
     * predefined questions. The user will choose, using the keyboard (e.g.,
     * numerically), the question they want to ask. They can make as many
     * inquiries as they want. When choosing the "Exit" option, a farewell
     * message will be sent, and the session will be closed.
     *
     *
     */
    public static void main(String[] args)  {
        // TODO code application logic here

        // crear los hilos aquí
        final int port = 1234;
        
        

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Zerbitzua hasierazten  " + port+" portuan");
            
            while(true){
                /* cliente conectadoa */
                Socket clientSocket = serverSocket.accept();
                System.out.println("Klientea konektatuta :"+ clientSocket.getInetAddress());
                
                /*harien sorkuntza*/
                Thread tClient = new Thread(new ClientResponder(clientSocket));
                tClient.start();
                
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

}
