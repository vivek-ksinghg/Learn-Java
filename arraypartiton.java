import java.util.*;
public class arraypartiton {
    public static int sum(int arr[]){
        int n=arr.length;
        int totalsum=0;
        for(int i=0;i<n;i++){
            totalsum+=arr[i];
        }
        return totalsum;
    }
    public static boolean partition(int arr[]){
        int totalsum=sum(arr);
        int n=arr.length;
        int prefixSum=0;
        for(int i=0;i<n;i++){
            prefixSum+=arr[i];
         int suffixSum=totalsum-prefixSum;
         if(prefixSum==suffixSum){
            return true;
         }
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter the size of array");
        int size = sc.nextInt();

        int arr[] = new int[size];
        System.out.println("enter the " + size + " elements");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("partiton is posible:"+partition(arr));
        
    }
}
