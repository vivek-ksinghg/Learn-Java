public class reversearray {
    public static void reverse(int arr[]) {
        int count=0;
        int newarr[]=new int[arr.length];
        for(int i=arr.length-1;i>=0;i--){
newarr[count++]=arr[i];
        }
        for(int i=0;i<arr.length;i++){
        System.err.print(newarr[i]+" ");
        }
        return;
        
    }
    public static void main(String[] args) {
        int arr[]={1,5,3,9,7,6};

        reverse(arr);
        
    }
}
