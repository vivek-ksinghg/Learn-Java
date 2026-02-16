public class sortedarray {
    public static boolean printarr(int arr[],int idx) {
if(idx==arr.length-1){
    return true;

}
        if(arr[idx]<arr[idx+1]){
            return printarr(arr,idx+1);    
          }  else{
                return false;
            }
        

            }
        
        
    
    public static void main(String[] args) {

        int arr[]={1,2,3,4,5};
       System.out.println( printarr(arr,0));
        
    }
}
