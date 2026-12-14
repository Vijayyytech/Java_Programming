import java.io.FileWriter;
import java.io.IOException;
public class fileWrite{
    public static void main(String[] args){
        try{
             FileWriter writer = new FileWriter("mytext.txt");
             writer.write("Hello i am vijju Tripathi.");
             writer.close();
             System.out.println("Text in the file written done.");
        }
        catch(IOException e){
           System.out.println("Some error occured!");
           e.getStackTrace();
        }
    }
}