import java.util.*;
public class sumOfDig {
    public static void main(String[] args) {
        System.out.println("Enter a number to find ot sum of digits :");

        Scanner obj = new Scanner(System.in);
        int n = obj.nextInt();
        int sum = 0;

        while(n>0)
        {
            int mod =n%10;
            sum= mod+sum;
            n=n/10;
        }

        System.out.println("The sum of the digits is: " + sum);
    }
}
