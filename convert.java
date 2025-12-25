import java.util.*;
public class convert {
    public static void main(String[] args) {
        {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Enter the decimal number");
            int n=scanner.nextInt();
            String binary="";
            

            while (2<n) {
                int val =n/2;
                int rem=n%2;
                binary=rem+binary;
                n=val;
            }

             binary = "1" + binary;
            System.out.println("Binary number is : " + binary);
        }
    }
}













class Solution {
   static int floorSqrt(int n) {
        int res;
        
        if(n==1)
        {
            return n;
        }
        
    for(int i=1;i<=n/2;i++)
    {
        res =i*i;
        
        if(n==res)
        {
            return i;
        }
        
        if(n<res)
        {
            return i-1;
        }
        
        
    }
   
        
        
        
    }
       
       
       
       public static void main(String[] args){
          
            floorSqrt(n);
           
       }
        