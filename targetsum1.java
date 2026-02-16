import java .util.*;
    public class targetsum1 {
    
     public static void targetarrsum(int [] arr,int target){
         int count=0;
     for(int i=0;i<arr.length;i++){
         for(int j=i+1;j<arr.length;j++){
            
         if(arr[i]+arr[j]==target){
             count++;
         }
         }
     } 
             
             
         System.out.println("total number of pair in the array equal to sum:"+count);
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
         System.out.println("enter the target element");
         int x=sc.nextInt();
         targetarrsum(array, x);
     }
     
 }

    

