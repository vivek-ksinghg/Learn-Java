public class countSort {
    public static int basicCountsort(int [] arr){
        int max=0;
        int ans=0;
        for(int i=0;i<arr.length;i++){
            if(max>arr[i]){
                ans=max;
            }else{
                max=arr[i];            
            }
        }
        return max;
    }
    public static void main(String[] args) {
        int arr[]={4,2,18,3,1,9};
       
       System.out.println("maximum of array="+basicCountsort(arr));
    }
}
