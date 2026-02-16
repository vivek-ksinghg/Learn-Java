public class selectionsort1 {
    public static void selection(int[] arr){
        int n=arr.length;

        for(int i=0;i<n-1;i++){
            int minimum=i;
            for(int j=i+1;j<n;j++){
                if(arr[j]<arr[minimum]){
                    minimum=j;
                }
            }
            int temp=arr[i];
            arr[i]=arr[minimum];
            arr[minimum]=temp;
        }
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String[] args) {
        int []arr={4,6,1,8,3};
selection(arr);
    }
}
