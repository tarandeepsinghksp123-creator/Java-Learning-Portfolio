package ExceptionHandling;

import java.util.Scanner;

public class FinallyBlock {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the dividend");
        int dividend = sc.nextInt();
        System.out.println("Enter the divisor");
        int divisor = sc.nextInt();

        try {
            int result = dividend / divisor ;
            System.out.println("The result is : " +result);
        }
        catch (ArithmeticException e) {
            System.out.println("The code is not valid !");
        }
        finally {
            System.out.println("The code is executed");
        }
    }
    
}
