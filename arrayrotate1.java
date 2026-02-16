
// now this wrong code

import java .util.*;
public class arrayrotate1 {
    
    public static  void   printarr(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void swap(int arr [],int i,int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;

    }
    public static void rotate(int [] arr,int i,int j ) {
        while(i<j){
            swap(arr,i,j);
            i++;
            j++;
        }
        
    }
    public static void newarr(int [] arr,int k){
        int n=arr.length;
        k=k%n;
        rotate(arr, 0,n-k-1);
        rotate(arr,n-k,n-1);
        rotate(arr, 0, n-1);

        }


    public  static void main(String [] args){
        Scanner sc=new Scanner(System .in);
        System.out.println("enter the k");
        int k=sc.nextInt();
        System.out.println("enter the size of array");
        int size=sc.nextInt();
        System.out.println("enter the "+size+" elements");
        int arr[]=new int [size];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }

        newarr(arr,k);
        System.out.println("array after rotation");
        printarr(arr);
    
        }

     




    }

