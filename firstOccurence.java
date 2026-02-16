public class firstOccurence {
    public static int firstoC(int arr[],int target){
      
        int si=0;
        int ei=arr.length-1;
   
        
        int fc=-1;
        while(si<=ei){
            int mid=si+(ei-si)/2;
        if(arr[mid]==target)
        {   
            fc=mid;
            ei=mid-1;
        }else if(arr[mid]>target){
         ei=mid-1;
        }else{
           
            si=mid+1;
        }
    }
        return fc;
    }
    public static void main(String[] args) {
        int arr[]={1,2,2,3,3,4,5,5,5,5,6};
       int target=5;
     
       System.out.println(firstoC(arr, target));
    }
}
