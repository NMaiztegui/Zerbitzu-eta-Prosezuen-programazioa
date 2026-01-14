/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tcpserver3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import tcpclient3.MyObject;

/**
 *
 * @author maiztegui.naroa
 */
public class TCPServer3 {

    /**
     *  /**
     * Create a server that receives the client's name as text and age as a
     * number (int). The server should then respond with whether the client is
     * of legal age or not. Example: "Jon that is 17 years old, you are not of
     * legal age."
     *
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        final int port = 9762;

        try {

            /*konexioa */
            InetAddress localHost = InetAddress.getLocalHost();
            System.out.println("Server is waiting for a connection on "
                    + localHost.getHostAddress() + ":" + port);
            ServerSocket serverSocket = new ServerSocket(port);

            /* cliente konektatu*/
            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Client connected from: "
                        + clientSocket.getInetAddress());

                // Create input and output streams for the client
                InputStream inputStream = clientSocket.getInputStream();
                OutputStream outputStream = clientSocket.getOutputStream();

                // to read input object
                ObjectInput objectInput = new ObjectInputStream(inputStream);
                // To send a responsive message 

                PrintWriter writer = new PrintWriter(outputStream, true);
                try {
                    MyObject recivedObject = (MyObject) objectInput.readObject();
                    if (recivedObject.getAge() < 18) {
                        writer.println(recivedObject.getName() + " that is " + recivedObject.getAge() + " years old, is not of legal age");
                        System.out.println("Message send to the cliente");

                    } else {
                        writer.println(recivedObject.getName() + " that is " + recivedObject.getAge() + " years old, is of legal age");
                        System.out.println("Message send to the cliente");
                    }
                } catch (IOException | ClassNotFoundException e) {
                    e.printStackTrace();
                }

                // Close the client connection
                clientSocket.close();

            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
