import java.util.*;

public class function4{
    public static void grea(int a,int b){
        if(a>b)
        {
            System.out.println("a is greater than b:"+a);
        }
        else{
            System.out.println("a is less than b:");
        }
      //  return 0;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the first number:");
        int c=sc.nextInt();
        System.out.println("enter the second number:");
        int d=sc.nextInt();

      grea(c,d);
      
        
    }

}