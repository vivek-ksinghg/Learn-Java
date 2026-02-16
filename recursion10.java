import java.util.*;
public class recursion10 {
   static int sum=0;
    public static void add(int num){
        
        if(num<10){
     sum+=num;
     System.out.println(sum);
     return;

        }
     int rem=num%10;
     sum+=rem;
   add(num/10);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number: ");
        int num=sc.nextInt();
        add(num);
    }
}
