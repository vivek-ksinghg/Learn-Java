import java.util.*;
public class arra1 {

    public static void main(String [] args){

        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of  array");

        int size=sc.nextInt();
        int arr[]=new int[size];

        System.out.println("enter the "+size+"elements");

        for(int i=0;i<size;i++){

arr[i]=sc.nextInt();

        }

        int ans=-1;
        System.out.println("enter the value who founded:");
        int x =sc.nextInt();

        for(int i=0;i<size;i++){
            if(arr[i]==x){
              
                ans=i;
                   break;
            }
       
      

       
        }
  System.out.println(ans);


        
    }



        

    
}
