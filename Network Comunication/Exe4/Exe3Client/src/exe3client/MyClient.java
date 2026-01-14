/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exe3client;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.Socket;

/**
 *
 * @author maiztegui.naroa
 */
public class MyClient {
    private String serverAddress = "192.168.65.129";
    final int port;

    public MyClient(int portua) {
        this.port = portua;
    }

    public void runClient() {
     
        try (Socket socket = new Socket(serverAddress, port)) {
            // Create input and output streams for the server
            InputStream inputStream = socket.getInputStream();
            OutputStream outputStream = socket.getOutputStream();

            //to read input data
            DataInputStream dataInput = new DataInputStream(inputStream);

            //recivir numero del cliente
            int recivedInt = dataInput.readInt();
            System.out.println("Message recived from the server: ");
            System.out.println("Im client number: " + recivedInt);
            socket.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
