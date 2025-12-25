import java.util.*;

public class leap{
    public static void main(String[] args) {
        System.out.println("enter the year");
        Scanner obj = new  Scanner(System.in);
        int yr = obj.nextInt();
        
        if((yr%4==0 && yr%100!=0 ) || yr%400==0)
        {
         
            
            System.out.println(" This is Leap year");
        }
       
        
        

        else{
            System.out.println("Not a leap year");
        }
}
}
