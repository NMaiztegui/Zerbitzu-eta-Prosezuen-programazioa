/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tcpclient;

import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;

/**
 *
 * @author maiztegui.naroa
 */
public class TCPClient {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws UnknownHostException {
        // TODO code application logic here

        //final String serverAddress = "localhost";
        final int port = 9862;
        InetAddress serverAddress = InetAddress.getLocalHost();
        try (Socket socket = new Socket(serverAddress, port)) {
            // Create input and output streams for the server
            InputStream inputStream = socket.getInputStream();
            OutputStream outputStream = socket.getOutputStream();

            //to read input data
            DataInputStream dataInput = new DataInputStream(inputStream);
            // to send inter data 
            DataOutputStream dataOutput = new DataOutputStream(outputStream);

            // mandar numero nuevo al cliente
            dataOutput.writeInt(15);

            //recivir numero del cliente
            int recivedInt = dataInput.readInt();
            System.out.println("Message recived from the server: " + recivedInt);
            socket.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
