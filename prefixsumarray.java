import java.util.*;
public class prefixsumarray {
    public static void printarr(int arr[]){
        int n=arr.length;
for(int i=0;i<n;i++){
    System.out.print(arr[i]+" ");
}
System.out.println();
    }

    public static int [] prefixsum(int arr[]){
        int n=arr.length;
        int prefix[]=new int[n];

        prefix[0]=arr[0];
        for(int i= 1;i<n;i++){
            prefix[i]=prefix[i-1]+arr[i];

        }

        return prefix;

    }
   public static void main(String args []){
    Scanner sc=new Scanner(System.in);
    System.out.println("enter the size of array");

    int size= sc.nextInt();

    int [] arr=new int[size] ;
    for(int i= 0;i<size;i++){

        arr[i]=sc.nextInt();

    }
    System.out.println("orginal array");
    printarr(arr);
int ans[]=prefixsum(arr);
System.out.println("sum of prefix array");
printarr(ans);

   } 
}
