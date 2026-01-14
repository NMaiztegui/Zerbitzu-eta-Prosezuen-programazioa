/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exe5tcpcliente;

import StudentObject.Student;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;

import java.io.ObjectOutputStream;

/**
 *
 * @author maiztegui.naroa
 */
public class Exe5TCPServer {

    /**
     * @param args the command line arguments the client sends an object of type
     * "Student" (int id, string name, int age, float distanceToCollege) to the
     * server. The client will have filled in the variables name, age, and
     * distanceToCollege. Once the server receives the object, it will assign an
     * "id" and return the object to the client. The client will then display
     * all the data in the console.
     */
    public static void main(String[] args) {
        // TODO code application logic here

        final int port = 9876;

        try {
            InetAddress localHost = InetAddress.getLocalHost();
            System.out.println("Server is waiting for a connection on "
                    + localHost.getHostAddress() + ":" + port);
            ServerSocket serverSocket = new ServerSocket(port);

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Client connected from: "
                        + clientSocket.getInetAddress());
                // Create input and output streams 
                InputStream inputStream = clientSocket.getInputStream();
                OutputStream outputStream = clientSocket.getOutputStream();
                
                // to read input object
                ObjectInputStream objectInput = new ObjectInputStream(inputStream);
                ObjectOutputStream objectOutput = new ObjectOutputStream(outputStream);
                try {
                    Student recivedObject = (Student) objectInput.readObject();
                    if (recivedObject != null){
                        System.out.println("Message recived form the client...");
                        
                    recivedObject.setId(1);
                    objectOutput.writeObject(recivedObject);
                        System.out.println("id added to the object and sendded..");
                        
                    }
                    
                   
                } catch (IOException | ClassNotFoundException e) {
                    e.printStackTrace();
                }
                
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

}
