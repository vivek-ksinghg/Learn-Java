import java.util.*;
public class fuction6 {

    public static int num(float n)
    {
        if(n>=18)
        {
            System.out.println("this person is eligible for vote");
        }
        else{
            System.out.println("not eligible for vote");
        }
        return 1;
        
    } 

    public static void main(String[] args) {
        Scanner sc=new Scanner(System .in);
        System.out.println("enter the age of person:");
        float a=sc.nextFloat();

        System.out.println(num(a));
    }
    
}
