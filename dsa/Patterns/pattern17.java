package dsa.Patterns;

public class pattern17 {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5 - i; j++) {
                System.out.print(" ");
            }
            char ch = 'A';
            int breakpoint = (2 * i - 1) / 2 ;
            for (int k = 1; k <= 2 * i - 1; k++) {
                System.out.print(ch);
                if (k <= breakpoint){
                    ch++ ;
                } 
                else {
                    ch-- ;
                }
            }
            for (int l = 1; l <= 5 - i + 1; l++) {
                System.out.print(" ");

            }
            System.out.println();
        }
        
    }
    
}
