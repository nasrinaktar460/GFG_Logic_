import java.util.*;

public class closeDiv {
    public static void main(String[] args) {
        System.out.println("Enter Two number n and m ");
        Scanner obj = new Scanner(System.in);
        int n = obj.nextInt();
        int m = obj.nextInt();
        
           /*int a = n/m;
            int x = a*m;
            System.out.println(x);
            System.out.println("hu");
            */
        //int val = x/m;
        int x=n%m;
        float val= (float)x/m;
        int res =0;
        
         if(val>=0.5)
        {
           res = (n/m+1)*m;
           
         }

        else if(val<5)
        {
            res = n/m*m;
            
        }
            System.out.println(res);
        }
}




