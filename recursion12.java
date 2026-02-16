import java.util.*;
public class recursion12 {

    public static boolean array(int x,int idx,int arr[]){

       if(idx == arr.length){
        return false;
    
       }
       if(arr[idx]==x){
        return true;
       }
       if(array(x,idx+1,arr)){
        return true;
       }else{
       return false;
       }

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of array");
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
   System.out.println(array(2,0,arr));

    }
}
