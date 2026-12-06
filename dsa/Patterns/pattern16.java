package dsa.Patterns;

public class pattern16 {
    public static void main(String[] args) {
        char n = 'E';
        for (char c = 'A'; c <= n; c++) {
            for (char ch = 'A'; ch <= c; ch++) {
                System.out.print(c);
            }
            System.out.println();
        }
    }

}
    

