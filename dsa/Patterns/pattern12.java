package dsa.Patterns;

public class pattern12 {
    public static void main(String[] args) {
        int n = 5;
        int stars = 2 * (n-1);
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            for (int j = 1 ; j <=stars ; j++){
                System.out.print(" ");
            }
            for (int j = i ; j >= 1 ;j--){
                System.out.print(j);
            }
            stars -= 2 ;
            System.out.println();

        }
    }
}
