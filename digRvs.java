import java.util.*;
public class digRvs {
    public static void main(String[] args) {
        System.out.println("Enter a number to reverse");
        Scanner obj = new Scanner(System.in);
        int num = obj.nextInt();

        int res =0;
        int palim = num;
       while(num>0)
        {
            
            res = (res * 10) + (num % 10);

            num = num / 10;
        }
            
        if(res==palim)
        {
            System.out.println("The number is palindrome");
        }
        else
        {
            System.out.println("The number is not a palindrome");
        }


         System.out.println(res);
       
        /*ring s1 = Integer.toString(num);
        String revers = " ";
        char ch ;
        for(int i =s1.length()-1;i>=0;i--)
        {
            ch =s1.charAt(i);
            revers= revers+ch;
        }  
        System.out.println(revers);*/
        // rev = num % 10
         // res = (10*num)+rev;
    }
}

