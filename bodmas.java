import java.util.*;
public class bodmas {
    public static void main(String args[]){
        Scanner fl=new  Scanner(System.in);
        System.out.println("enter a first number:");
        float a=fl.nextFloat();
        System.out.println("enter the second number:");
        float b=fl.nextFloat();
        System.out.println("enter the third number:");
        float c=fl.nextFloat();
        System.out.println("enter the fourth number: ");
        int d=fl.nextInt();
        System.out.println("enter the fifth number:");
        int e=fl.nextInt();
          float f;
          f=a*b-c/d+e;

          System.out.print("final answer is:");
          System .out.print(f);

;


    }
    
}
