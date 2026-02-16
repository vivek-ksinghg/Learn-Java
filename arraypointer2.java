import java.util.*;
public class arraypointer2 {

    public static void printarr(int arr[]){
        int n=arr.length;
        for(int i=0;i<n;i++){
            System.out.print(arr[i]);
        }
        System.out.println();
    }
    public static void swap(int arr[],int i, int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;

    }
    public static void sorted(int arr[]){
        int n=arr.length;
        int left=0;
        int right=n-1;
        while(left<right){
            if(arr[left]==1 && arr[right]==0){
                swap(arr,left,right);
                    left++;
                    right--;
                
                if(arr[left]==0){
                    left++;
                }
                if(arr[right]==1){
                    right--;
                }
            }
        }
    }
    public static void main(String [] args){

        Scanner sc=new Scanner(System .in);
        System.out.println("enter the size of array");
        int size=sc.nextInt();

        int arr[]=new int[size];
        int n=arr.length;
        System.out.println("enter the"+size+"elements");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();

        }

        System.out.println("original array");
        printarr(arr);
        sorted(arr);
        System.out.println("sorted array");
printarr(arr);
    }
    
}
