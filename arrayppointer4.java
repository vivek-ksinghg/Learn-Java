
    import java.util.*;
    public class arrayppointer4 {


    public static void printarr(int arr[]){
        int n=arr.length;
for(int i=0;i<n;i++){
        System.out.print(arr[i]+" ");
}
System.out.println();

    }
    public static void swap(int arr[],int i,int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
    // public static void reverse(int arr []){
    //     int i=0;
    //     int j=arr.length-1;
    //     while(i<j){
    //         swap(arr,i,j);
    //         i++;
    //         j--;
    //     }
    // }

    public static int [] sortsquare( int arr[]){
        int n=arr.length;
        int left=0;
        int right=n-1;
        int ans[]=new int[n];
        int k=n-1;

        while(left<=right){
            if(Math.abs(arr[left] )> Math.abs(arr[right])){
           ans[k--]=arr[left]*arr[left];
           left++;
            }
            else{
                ans[k--]=arr[right]*arr[right];
                right--;
            }

      

        }
        return ans;

    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of array");
        int size=sc.nextInt();


        int arr[]=new int[size];
        System.out.println("enter the "+size+"elements");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }

        System.out.println("orignal array");
        printarr(arr);
       int ans[]= sortsquare(arr);
        System.out.println("sorted array");
       // reverse(ans);
        printarr(ans);




    }
}

