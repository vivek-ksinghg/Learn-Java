import java.util.*;
public class whileloop {
    public static void main(String args[]){
        Scanner op=new Scanner(System.in);
        System.out.println("enter the number");
        int num=op .nextInt();
        int r,sum=0;
        int num1;
        num1=num;

        while(num>0){
            r=num%10;
            sum=r+(sum*10);
            num=num/10;
        }
        System.out.print("sum=");
        System.out.println(sum);
        if(sum==num1)
        {
            System.out.println("given number is pallidrome number");
        
        }
        else{
            System.out.println("given number is not pallidrome number");
        }
    }


    
}
