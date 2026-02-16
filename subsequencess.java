import java.util.*;
public class subsequencess {
   public static void ssa(int arr[],int n, int idx,int sum){

       if(idx>=n){
        System.out.println(sum);
        return;
        
   }

    ssa(arr,n,idx+1,sum);
    ssa(arr,n,idx+1,sum+arr[idx]);


    }
    public static void main(String[] args) {
        int arr[]={2,4,5};
        int n=arr.length;

     ssa(arr,n,0,0);


    }
}
