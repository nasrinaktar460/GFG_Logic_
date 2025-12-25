import java.util.Scanner;

public class dice {
    public static void main(String[] args) {
        System.out.println("Enter surface valu");
        Scanner obj = new Scanner(System.in);
        int  sur1 = obj.nextInt();
        if(sur1>=7)
        {
            System.out.println("invalid Enter");
        }
        else {
            int sur2= 7-sur1;
            System.out.println("opposite side is "+sur2);
    }
}
}

