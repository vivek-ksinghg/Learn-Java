public class sortedrecursion {
    public static boolean sorted(int  []arr,int idx){
        if(idx==arr.length-1){

            return true;
        }
if(arr[idx]>=arr[idx+1]){
    return false ;
}
    
        return   sorted(arr,idx+1);
    
    }
  

    
    public static void main(String args []){

        int arr[]={1,2,5,3};
       System.out.println( sorted(arr,0));

    }
}

