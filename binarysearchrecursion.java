public class binarysearchrecursion {
    static boolean binary(int arr[],int si,int end,int target){
        if(si>end){
            return false;
        }

        int mid=si+(end-si)/2;
        if(arr[mid]==target){
            return true;
        }else if(target<arr[mid]){
           return binary(arr, si, mid-1, target);
        }else {
            return binary(arr, mid+1, end, target);
        }
    }
    public static void main(String[] args) {
        int arr[]={2,4,6,7,8,10};
        int n=arr.length;
        int tar=6;

        
        System.out.println(binary(arr, 0, n-1, tar));

        
    }
}
