import java.util.*;
public class arrays2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size");
        int size=sc.nextInt();
        int num[]=new int[size];
       
        for(int i=0;i<=size;i++){
            num[i]=sc.nextInt();
        }

        for(int i=0;i<size;i++)
        {
            if(num[3]==50)
            {
                System.out.println("find");
            }
            else{
                System.out.println("did not find");
            }
        }

    }
    
}
