import java .util.*;
public class suffixsum {
    public static void printarr(int arr[]){
        for(int i=0;i<arr.length;i++){
System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    
    public static int [] sumsuffix(int arr[]){
        int n=arr.length;
 arr[n-1]=arr[n-1];
        for(int i=n-2;i>=0;i--){
            arr[i]=arr[i]+arr[i+1];
        }

        return arr;

    }
    public static void main(String [] args){
Scanner sc=new Scanner (System .in);
System.out.println("enter the size of array");
int size=sc.nextInt();

int arr[]= new int [size];
System.out.println("enter the "+size+" elements");
for(int i=0;i<size;i++){
    arr[i]=sc.nextInt();
}
System.out.println("orignal array");
printarr(arr);
int [] ans=sumsuffix(arr);
System.out.println("suffix sum array");
printarr(ans);


    }
    
}
