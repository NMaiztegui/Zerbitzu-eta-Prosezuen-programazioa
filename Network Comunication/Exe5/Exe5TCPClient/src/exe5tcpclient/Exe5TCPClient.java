/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exe5tcpclient;

import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.net.UnknownHostException;

import java.net.InetAddress;
import java.net.Socket;
import StudentObject.Student;
import java.io.ObjectInput;
import java.io.ObjectInputStream;

/**
 *
 * @author maiztegui.naroa
 */
public class Exe5TCPClient {

    /**
     * @param args the command line arguments the client sends an object of type
     * "Student" (int id, string name, int age, float distanceToCollege) to the
     * server. The client will have filled in the variables name, age, and
     * distanceToCollege. Once the server receives the object, it will assign an
     * "id" and return the object to the client. The client will then display
     * all the data in the console.
     */
    public static void main(String[] args) throws UnknownHostException, ClassNotFoundException {
        // TODO code application logic here

        final int port = 9876;
        InetAddress serverAddress = InetAddress.getLocalHost();
        try (Socket socket = new Socket(serverAddress, port)) {
            //crear output stream to send message to the server 
            OutputStream outputStream = socket.getOutputStream();
            ObjectOutputStream objectOutput = new ObjectOutputStream(outputStream);

            // create an input stream to recive an read the messaged sended by ther server
            InputStream inputStream = socket.getInputStream();
            ObjectInputStream objectInput = new ObjectInputStream(inputStream);
            
            
            // send the object 
            objectOutput.writeObject(new Student("Alex", 25, 10));
            objectOutput.flush();

            System.out.println("Message send to the server...");
            
            // to be able to read teh data on he object send by the server
            Student recivedObject = (Student) objectInput.readObject();
            
            if(recivedObject != null && recivedObject.id != -1){
                System.out.println("The server has assigned a id to the object:"
                        + recivedObject.id+" - "+ recivedObject.name+" - "+ recivedObject.age+" - "+recivedObject.distanceToCollege+"km");
            }else{
                System.out.println("Unexpected error ocurred; there must be an error with the object");
            }

        } catch (IOException ex) {
            System.getLogger(Exe5TCPClient.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

}
