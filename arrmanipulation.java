import java.util.Scanner;

public class arrmanipulation {
 
     public static void unique(int [] arr){
         int count=-1;
         
     for(int i=0;i<arr.length;i++){
         for(int j=i+1;j<arr.length;j++){
            
         if(arr[i]==arr[j]){
            arr[i]=-1;
            arr[j]=-1;
         }
         
         }

     }
     for(int i=0;i<arr.length;i++){
        if(arr[i]>0){
            count=arr[i];
        }
     
             
             
         System.out.println("unique number  in the array :"+count);
    }
    }
 
     public static void main(String args[]){
         Scanner sc=new Scanner(System.in);
         
         System.out.println("enter the size of the array");
         int size=sc.nextInt();
         
         int array[]=new int[size];
         System.out.println("enter the "+size+" elements");
         
         for(int i=0;i<array.length;i++){
             array[i]=sc.nextInt();
         }
         
         unique(array);
     }
     
 }
        
    

