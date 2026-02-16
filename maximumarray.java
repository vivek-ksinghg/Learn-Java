public class maximumarray {
    public static int sum(int arr[],int idx){
    
        if(idx==arr.length){
            return 0;
            

        }
        
  
     int ans= sum(arr,idx+1);
     return ans+arr[idx];

    }
    public static void main(String[] args) {
        int arr[]={3,1,4,2};
        int idx=0;

        System.out.println(sum(arr,idx));
    }
    
}
