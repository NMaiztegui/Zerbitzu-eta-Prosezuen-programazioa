/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package uploadfile;

import java.io.FileInputStream;
import org.apache.commons.net.ftp.FTPSClient;
/**
 *
 * @author maiztegui.naroa
 */
public class UploadFile {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        FTPSClient ftpClient = new FTPSClient();
        String password ="admin123";
        
        try {
            ftpClient.connect("127.0.0.1", 21);
            
            boolean acepted = ftpClient.login("maizt", password);
            System.out.println(acepted);
            if (acepted){
                System.out.println("Login succes");
                FileInputStream fileInputStream = new FileInputStream("src/uploadfile/Naroa_ftpFile.txt");
                
                ftpClient.storeFile("ftpFile_Naroa.txt", fileInputStream);
                 fileInputStream.close();
                
           
            }else{
                System.out.println("Login file..");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }
    
}
