import java.util.*;
public class factorial {
    public static int facto(int a){
    
        int prod=1;
for(int i=1;i<=a;i++)
{
    prod=prod*i;
}
    System.out.println(prod);
    return 0;

    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
System.out.println("enter the number:");
        int a=sc.nextInt();

      //  System.out.println(facto(a));
facto(a);
    }
    }
    

