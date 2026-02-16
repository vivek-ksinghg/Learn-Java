import java.util.*;
public class rangeQuery {
 
    public static int [] prefixsum(int arr[]){
        int n=arr.length;
       

        for(int i=1;i<n;i++){
            arr[i]+=arr[i-1];
        }
        return arr;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of array");
        int size=sc.nextInt();

        int arr[]=new int[size+1];
        
        System.out.println("enter the "+size+" elements");
        for(int i=1;i<=size;i++){
            arr[i]=sc.nextInt();
        }
    
        int ans[]=prefixsum(arr);
     

        System.out.print("enter the value of queries(q)");
        int q=sc.nextInt();
     

        while(q-->0){
            System.out.println("enter the value of l");
            int l=sc.nextInt();
            System.out.println("enter the value of r");
            int r=sc.nextInt();
            int answer= ans[r]- ans[l-1];

        
        System.out.println("sum of array from "+l +" to "+r+" :"+answer);
        }
    }
}
