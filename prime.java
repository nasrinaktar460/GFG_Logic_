import java.util.*;
public class prime {
    public static void main(String[] args) {
       System.out.println("Enter the number to check prime or not");
         Scanner obj = new Scanner(System.in);

        int num = obj.nextInt();
        if(num==1)
        {
            System.out.println("this is prime");
        }


       // int i;
        //for(i =2; i<num/2+1;i++)
      //{
            //if(num%i==0)
            //{
                //System.out.println("Not a prime number");
                //break;
            //}
     // }
        //if(num/2+1 == i)
      //{
        //System.out.println("This is a prime number");

      //}
      

  

         int i;
        for(i =2; i*i<=num;i++)
      {
            if(num%i==0)
            {
                System.out.println("Not a prime number");
                break;
            }
      }
        if(i*i>num) 
        {
            System.out.println("this is prime");
        }
      


    }
}
