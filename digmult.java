import java.util.*;
public class digmult {
    public static void main(String[] args) {
        System.out.println("Enter the number for multiplier");
        Scanner obj = new Scanner(System.in);
        int num = obj.nextInt();
        int mul =1;
        while (num>0) {
            
             mul = mul*(num % 10);
            
            num = num / 10;
        }
        System.out.println(mul);
    }
}
