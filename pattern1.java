import java.util.*;
public class pattern1 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number");
        int a=sc.nextInt();

       for(int i=1;i<=a;i++){
        for(int j=1;j<=10;j++)
        {
            System.out.print("*");
        }
        System.out.print("\n");
       }
}
}