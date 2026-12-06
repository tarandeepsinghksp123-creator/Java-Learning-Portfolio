package ExceptionHandling;

import java.util.Scanner;

public class MultipleExceptionHandle {
    public static void main(String[] args) {
        int arr[] = {10,20,30,40};
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the divisor");
        int divisor = sc.nextInt();
        
        try {
            System.out.println(arr[2]);
            System.out.println(arr[1]/divisor);
        }
        catch (ArrayIndexOutOfBoundsException e){
            System.out.println(e.getMessage());
        }
        catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
        finally {
            System.out.println("The code is executed");
        }

        
    }
    
}
