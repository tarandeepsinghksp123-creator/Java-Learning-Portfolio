package ExceptionHandling;

import java.util.*;

public class AgeValidation {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the age");
        int age = sc.nextInt();

        try {
            if (age < 18) {
                throw new IllegalArgumentException ("Age must be 18 or above");
   
              }
              
              System.out.println("You are elligible"); 
            }
            catch (IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
        
    }

}
