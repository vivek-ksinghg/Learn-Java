import java.util.*;
public class calculator {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the first number:");
        int a=sc.nextInt();
        System.out.println("enter the second number:");

        int b=sc.nextInt();
     
      System.out.println("enter the operation buttom:");
      int buttom=sc.nextInt();
      
int d=a+b;
        switch(buttom){
            case 1:System.out.println(d);
            break;
            case 2:System.out.println(a-b);
            break;
            case 3:System.out.println(a*b);
break;
            case 4:System.out.println(a/b);
            break;

            default:System.out.println("thank you");


        }
    }

    
}
