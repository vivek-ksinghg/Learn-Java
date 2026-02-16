public class rotatedbinarysearch {
    static int rotated(int arr[],int x){

        int n=arr.length;
        int si=0;
        int ei=n-1;
        

        while(si<=ei){
          int mid=si+(ei-si)/2;
          if(arr[mid]==x){
            return mid;
          }
         else if(arr[mid]<arr[ei]){ //sorted part
if(x>arr[mid] && x<=arr[ei]){
    si=mid+1;
}else{
    ei=mid-1;
}

        }else{
            if(x>=arr[si] && x<arr[mid]){
                ei=mid-1;
            }else{
                si=mid+1;
            }
        }
        }
        return -1;
    }
    public static void main(String [] args ){

        int arr[]={3,4,5,1,2};
        int x=4;

      System.out.println( rotated(arr, x));
    }
}
