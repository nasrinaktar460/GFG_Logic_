import java.util.*;
public class ractengle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter 4 sides of rectangle:");
        int side1 = scanner.nextInt();
        int side2 = scanner.nextInt();
        int side3 = scanner.nextInt();
        int side4 = scanner.nextInt();


        if(side1 == side3 && side2 == side4 ){
            System.out.println("Valid Rectangle");
        }
         else 
            System.out.println("Invalid Rectangle");
        
}
}
