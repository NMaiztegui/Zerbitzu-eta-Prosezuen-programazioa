/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tcpclient3;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;

/**
 *
 * @author maiztegui.naroa
 */
public class TCPClient3 {

     /**
     Create a server that receives the client's name as text and age as a number (int). 
     The server should then respond with whether the client is of legal age or not. 
      Example: "Jon that is 17 years old, you are not of legal age."
      * 
     * @param args
     * @throws java.net.UnknownHostException
     */
    public static void main(String[] args)throws UnknownHostException {
        // TODO code application logic here
        
        //final String serverAddress = "localhost";
        final int port = 9762;
        InetAddress serverAddress = InetAddress.getLocalHost();
        try (Socket socket = new Socket(serverAddress, port)) {
            
            // Create input and output streams for the server
            InputStream inputStream = socket.getInputStream();
            OutputStream outputStream = socket.getOutputStream();
            BufferedReader reader = new BufferedReader(
                        new InputStreamReader(inputStream));

            // to send the object 
            ObjectOutputStream objectOutput = new ObjectOutputStream(outputStream);
            // pasar el objeto (klase objeto )
            objectOutput.writeObject(new MyObject("Jon",20));
            objectOutput.flush();
            
            System.out.println("Messagesend to the server");
            String clientMessage = reader.readLine();
            System.out.println("Received from client: " + clientMessage);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
}
