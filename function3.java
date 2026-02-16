import java.util.*;
public class function3 {
    public static int avg(int a,int b,int c){
        int d;
        d=(a+b+c)/3;
        return d;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the first number");
        int e=sc.nextInt();
        System.out.println("enter the second number");
        int f=sc.nextInt();
        System.out.println("enter the third number");
        int g=sc.nextInt();
        System.out.println("average of numbers:"+avg(e,f,g));
    }
    
}
