package ExceptionHandling;
import java.io.IOException;

public class CheckedException {
    public static void main(String[] args) {
        try {
            throw new IOException("File error occured!");
            
        }
        catch (IOException e) {
            System.out.println(e.getMessage());

        }
        
    }
    
}
