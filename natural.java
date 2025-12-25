import java.util.*;

public class natural {
    public static void main(String[] args) {
           System.out.println("Enter the natural number");

        Scanner obj = new Scanner(System.in);
        int n = obj.nextInt();
     
        //int sum = 0;
        //for(int i=1;i<=n;i++)
        //{
           // sum = i+sum;
        //}
        
        //System.out.println(sum);


        
        int result = (n*(n+1))/2;
        System.out.println(result);
    }
}
