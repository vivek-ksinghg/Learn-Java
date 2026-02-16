import java.util.*;

public class function1 {
    public static int smallest(int a, int b,int c){
        // if(a>b){
        // }
        // else if(b>c){
        //     System.out.println("the smallest number among three number is :"+c);
        // }
        // return 0;
        return Math.min(Math.min(a,b),c);
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the 1st number");
        int v=sc.nextInt();
        System.out.println("enter the 2nd number");
        int h=sc.nextInt();
        System.out.println("enter the 3rd number");
        int s=sc.nextInt();

        System.out.println(smallest(v,h,s));
        
    }
}
    

