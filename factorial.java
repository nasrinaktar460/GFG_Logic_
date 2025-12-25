import java.util.*;
public class factorial {
    public static void main(String[] args) {
        System.out.println("Enter the number ");
        Scanner scanner = new Scanner(System.in);
        int num = scanner.nextInt();
        
        int result = factorial(num);
        System.out.println("The factorial of " + num + " is " + result);
    }

    public static int factorial(int num) {
        if (num == 0) {
            return 1;
        }


        if(num < 0){
            System.out.println("Factorial is not defined for negative numbers.");
           return -1; 
        }


       // return num * factorial(num - 1);
        int ans = 1;
        for(int i = 1; i <= num; i++){
            ans = ans * i;
        }

        
        return ans;
    }
}
