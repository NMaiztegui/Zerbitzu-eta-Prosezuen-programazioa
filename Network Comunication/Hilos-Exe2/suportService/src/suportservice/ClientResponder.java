/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package suportservice;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.Socket;

/**
 *
 * @author maiztegui.naroa
 */
public class ClientResponder implements Runnable {

    private Socket clientSocket;

    public ClientResponder(Socket socket) {
        this.clientSocket = socket;
    }

    private String[] preguntas = {
        "1. How to reset my account password?",
        "2. How can I connect my device to a Wi-Fi network?",
        "3. How to troubleshoot printing issues on my printer?",
        "4. What steps should I follow to update my operating system software?",
        "5. How can I back up my important files?",
        "6. Exit"

    };

    @Override
    public void run() {

        try {
            InputStream inputStream = clientSocket.getInputStream();
            OutputStream outputStream = clientSocket.getOutputStream();

            // to read interger 
            DataInputStream dataInput = new DataInputStream(inputStream);

            // To send a responsive message 
            PrintWriter writer = new PrintWriter(outputStream, true);

            for (String pregunta : preguntas) {
                // mandar las pereguntas
                writer.println(pregunta);

            }

            if (dataInput.readInt() != -1) {
                int aukera = dataInput.readInt();
                switch (aukera) {
                    case 1:
                        writer.println("You can reset your password by following the recovery steps on the login page.");
                        break;
                    case 2:
                        writer.println("Go to the Wi-Fi settings on your device, choose the available network, and enter the password if necessary.");
                        break;
                    case 3:
                        writer.println("Check the printer connection, ink/paper levels, and restart the printer and computer if necessary.");
                        break;
                    case 4:
                        writer.println("Visit the operating system settings, search for 'Updates,' and follow the instructions to check and apply available updates.");
                        break;
                    case 5:
                        writer.println("You can back up your important files using cloud storage services or external storage devices like USB.");
                        break;
                    case 6:
                        writer.println("Exit.");
                        // Close the client connection
                        clientSocket.close();
                        break;

                }

            }

            // Close the client connection
            clientSocket.close();

        } catch (IOException ex) {
            System.getLogger(ClientResponder.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }

    }

}
