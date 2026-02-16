import java.util.*;
public class array2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System .in);
        System.out.println("enter the size of array");
        int size=sc.nextInt();
        String [] name=new String[size];
        for(int i=0;i<size;i++)
        {
            System.out.println("enter the "+i+"th name:");

            name [i] =sc.next();

        }

        for(int i=0;i<size;i++)
        {
           // System.out.println("print the name");
            System.out.println("name " + (i+1) +"is:" + name[i]);
        }
    }
    
}
