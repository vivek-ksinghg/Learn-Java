public class recursionarray {
    public static void array(int arr[],int idx){
        
    
        if(idx==arr.length){
            
            return;

        }
        System.out.print(arr[idx]+" ");
        array(arr,idx+1);
    
    }
    public static void main( String args[]){

        int arr[]={1,2,3,4,5};
        int idx=0;

        array(arr,idx);


    }
}
