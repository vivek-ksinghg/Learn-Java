import java.util.*;
public class bitmanipulation1 {
//setbit
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number");
        int a=sc.nextInt();
        System.out.println("enter the position:");
        int b=sc.nextInt();
         
        int bitmask=1<<b;

        int newnumber=bitmask|a;

        System.out.println(newnumber);
  
    }
    
}
