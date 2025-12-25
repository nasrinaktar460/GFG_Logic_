import java.util.*;
class Cat{
    String name;
    int age;
    String color;
}



public class arrayobj {
    
    public static void main(String[] args) {

      Cat cat1 =new Cat();
      cat1.name="coti";
        cat1.age=2;
        cat1.color="White";

        Cat cat2 =new Cat();
        cat2.name="teri";
        cat2.age=2;
        cat2.color="Gray";

        Cat cat3 =new Cat();
        cat3.name="chite";
        cat3.age=3;
        cat3.color="gray";




        Cat cats[] = new Cat[3];
        cats[0]=cat1;
        cats[1]=cat2;
        cats[2]=cat3;


        for(int i=0;i<cats.length;i++){
            System.out.println(cats[i].name + " " + cats[i].age + " " + cats[i].color);
            
        }
    }
}

