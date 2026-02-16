import java.util.*;
public class pattern4 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the row:");
        int a=sc.nextInt();
        System.out.println("enter the column:");
        int b=sc.nextInt();

        for(int i=1;i<a;i++){
            for(int j=i;j<=b;j++){
                System.out.print(j);
            }
            for(int j=1;j<=i-1;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
    
}
