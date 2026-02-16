import java.util.*;
public class method1  {
        public static int add(int a,int b) {
            int sum =a+b;
            return sum;
            
        }
        public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            System.out.println("enter the value");
            int a= sc.nextInt();
            int b=sc.nextInt();
            int su=add(a,b);
            System.out.println("sum is:"+su);
        }
    }
    

