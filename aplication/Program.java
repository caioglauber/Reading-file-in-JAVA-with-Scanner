
package aplication;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        
                
        File file = new File("C:\\Users\\caio_\\OneDrive\\Desktop\\"
                             + "JAVA\\UDEMY\\ECLIPSE\\Projetos-Udemy\\Lendo Arquivo\\Arquivo\\src\\aplication\\in.txt");
        Scanner sc = null;
        
        
        try{
            sc = new Scanner(file);
            
            while(sc.hasNextLine()){
                System.out.println(sc.nextLine());
            }
        }catch(IOException e){
            System.out.println("Erro: " + e.getMessage());
        }
        finally{
            if(sc != null){
                sc.close();
            }
        }
        
    }
}
