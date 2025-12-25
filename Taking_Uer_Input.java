import java.util.*;
class UserInput{
  public static void main(String[] args)
  {
    Scanner  cr = new Scanner(System.in);
    System.out.println("Enter the size of the arry:");
    int s=0;
    if(cr.hasNextInt())
    {
      s = cr.nextInt();
    }
    int [] arry = new int[s];
    System.out.println("Enter the element of the arry:");
    for(int i=0;i<s;i++)
    {
      if(cr.hasNextInt())
      {
        arry[i] = cr.nextInt();
      }
    }

  }
}
