import java.util.Scanner;
 
public class problemG {
    public static void main(String[] args) {
 
        Scanner sc = new Scanner(System.in);
 
        long N = sc.nextLong();
        long M = sc.nextLong();
 
        long S = (N % 10) + (M % 10);
 
        System.out.println(S);
    }
}
