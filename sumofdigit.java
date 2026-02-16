import java.util.*;
public class sumofdigit {
    public static int sum(int num){
        int r,add=0;
        while(num>0)
        {
            r=num%10;
            add=add+r;
            num/=10;
        }
        return add;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number:");
        int a=sc.nextInt();
        System.out.println("add of digit in this number is:");

        System.out.println(sum(a));
       


        
    }
    
}
