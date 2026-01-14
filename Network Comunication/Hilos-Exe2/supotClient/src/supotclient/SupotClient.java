/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package supotclient;

import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;

/**
 *
 * @author maiztegui.naroa
 */
public class SupotClient {

    /**
     * @param args the command line arguments * The server can handle multiple
     * clients simultaneously. Each client will be provided with a list of
     * predefined questions. The user will choose, using the keyboard (e.g.,
     * numerically), the question they want to ask. They can make as many
     * inquiries as they want. When choosing the "Exit" option, a farewell
     * message will be sent, and the session will be closed.
     *
     */
    public static void main(String[] args) throws IOException {
        // TODO code application logic here

        final int port = 1234;
        InetAddress serverAddress = InetAddress.getLocalHost();
        try (Socket socket = new Socket(serverAddress, port);) {

            //crear output stream to send message to the server 
            OutputStream outputStream = socket.getOutputStream();
            // create an input stream to recive an read the messaged sended by ther server
            InputStream inputStream = socket.getInputStream();
            
            
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
             // to send inter data 
            DataOutputStream dataOutput = new DataOutputStream(outputStream);

        } catch (UnknownHostException ex) {
            System.getLogger(SupotClient.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

}
