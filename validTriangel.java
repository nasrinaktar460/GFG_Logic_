import java.util.*;
public class validTriangel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 3 side of trainagel");
        int S1 = sc.nextInt();
        int S2 = sc.nextInt();
        int S3 = sc.nextInt();
        if (S1 <= 0 || S2 <= 0 || S3 <= 0) {
            System.out.println("Side lengths must be positive.");
            
        }

        
        if (S1 + S2 > S3 && S1 + S3 > S2 && S2 + S3 > S1) {
            System.out.println("Valid Triangle");
        } else {
            System.out.println("Invalid Triangle");
        }
    }
}
