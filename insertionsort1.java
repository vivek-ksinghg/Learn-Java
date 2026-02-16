public class insertionsort1 {
    public static void main(String[] args) {
        int []arr={6,8,4,2,7,9};
        int n=arr.length;

        for(int i=1;i<n;i++){
            int j=i;

            while(j>0 && arr[j]<arr[j-1]){
                int temp=arr[j];
                arr[j]=arr[j-1];
                arr[j-1]=temp;
            
            j--;
            }
        }
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
