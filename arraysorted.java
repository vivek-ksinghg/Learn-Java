 import java.util.*;
 public class arraysorted {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int [] array=new int[5];
        for(int i=0;i<5;i++)
        {
            System .out.println("enter the array element: ");
array[i]=sc.nextInt();
        }
        boolean isascending=true;

        for(int i=0;i<5-1;i++)
        {
            if(array[i]>array[i+1])
            {
isascending=false;
            }
          
        }
        if(isascending)
        {
            System.out.println("array in ascending order:");
        }
        else {
            System.out.println("array is not in ascending order:");
        }
    }
    
}
