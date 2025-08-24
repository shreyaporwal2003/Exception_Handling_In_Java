import java.io.FileReader;
import java.io.IOException;

class CheckedException{
    public static void main(String[] args){
        try{
            FileReader fr=new FileReader("file.txt");
        } catch(IOException e){
            System.out.println("File Not Found: "+ e.getMessage());
        }
    }
}