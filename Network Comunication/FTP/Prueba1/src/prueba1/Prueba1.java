/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package prueba1;

import org.apache.commons.net.ftp.FTPClient;
import org.apache.commons.net.ftp.FTPSClient;

/**
 *
 * @author maiztegui.naroa
 */
public class Prueba1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        // usar FTPS para conectar  y para que funcione
        FTPSClient ftpClient = new FTPSClient();
        String password="admin123";
        try {
            ftpClient.connect("127.0.0.1", 21);
            
            boolean acepted = ftpClient.login("urko", password);
            System.out.println(acepted);
            if (acepted){
                System.out.println("Login succes");
                
            System.out.println("Connected to FTP server.");
            }else{
                System.out.println("Login file..");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
}
