/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tcpserver;
import java.io.*;
import java.net.*;

/*exe 2*/
        
/**
 *
 * @author maiztegui.naroa
 */
public class TCPServer {

    
    public static void main(String[] args) {
        /* espera a que el cliente le mande un número */
         final int port = 9862;
         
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
                
                //to read input data
                DataInputStream dataInput = new DataInputStream(inputStream); 
               // to send inter data 
                DataOutputStream dataOutput = new DataOutputStream(outputStream);
                

                //recivir numero del cliente
                int recivedInt = dataInput.readInt();
                System.out.println("Message recived from the client: "+ recivedInt);
                
             
                // mandar numero nuevo al cliente
                dataOutput.writeInt(recivedInt + 5);

          
   

                // Close the client connection
                clientSocket.close();
            }
        }catch(IOException e){
            e.printStackTrace();
        }
    }
    
}
