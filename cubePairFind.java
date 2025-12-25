import java.util.Scanner;

public class cubePairFind {
    
 static int cubeFind(int n) {
        int count = 0;
        for (int a = 1; a <= n; a++) {
            for (int b = 0; b <= n; b++) {
                if (a * a * a + b * b * b == n) {
                    count++;
                }
            }
        }
        return count;
    }




    public static void main(String[] args) {
       System.out.println("Enter the number");
         Scanner scanner = new Scanner(System.in); 
            int num = scanner.nextInt();
           int result = cubeFind(num);
           System.out.println("The count of cube pairs is: " + result);

    }
}

