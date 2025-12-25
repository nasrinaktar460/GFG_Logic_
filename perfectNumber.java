import java.util.*;

public class perfectNumber {
    
 public static boolean perfact(int num)
        {
            int sum =0;
            for(int i=1;i<=num/2;i++)
            {
                if(num%i==0)
                {
                    sum=sum+i;
                }
            }


            if(sum==num)
            {
                return true;
            }
            else
            {
                return false;
            }
        }
public static void main(String[] args) {
        System.out.println("Enter the number to find out perfact number or not");
        Scanner scanner = new Scanner(System.in);
        int num = scanner.nextInt();
        boolean result = perfact(num);
        System.out.println(result);
    }
        
    
}
