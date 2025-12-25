import java.util.*;

public class naturalSquer {
    public static void main(String[] args) {

        System.out.println("Enter the natural number of squer");
        Scanner obj = new Scanner(System.in);
        int x = obj.nextInt();
        int squer =0;

        for(int i = 1; i<=x;i++)
        {
            squer = (i*i)+squer; 
        }
        System.out.println(squer);
    }
}
