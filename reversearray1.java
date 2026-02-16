public class reversearray1 {
    public static void swapArray(int arr[],int j,int i) {
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    
    }
public static void printarray(int arr[]) {
    for(int i=0;i<arr.length;i++){
        System.out.print(arr[i]+" ");
    }
    
}
    
    public static void reversearray(int arr[]){
        int i=0;
        int j=arr.length-1;
        while(i<j){
            swapArray(arr, j, i);
            i++;
            j--;
        }
    }
    public static void main(String[] args) {
        int arr[]={5,6,8,4,9,2};
        reversearray(arr);
        printarray(arr);


    }
}
