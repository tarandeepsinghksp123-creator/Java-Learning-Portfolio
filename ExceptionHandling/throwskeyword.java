package ExceptionHandling;
import java.util.*;

public class throwskeyword {
    
        static void checkage(int age) throws IllegalArgumentException {
            if (age < 18 ){
                throw new IllegalArgumentException("Age must be 18 or above!");
            }
            else {
                System.out.println("you are elligile to vote");
            }

        }
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the age ");
            int age = sc.nextInt();
            try {
                checkage(age);
            }
            catch (IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
        }

}
