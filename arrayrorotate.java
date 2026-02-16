public class arrayrorotate {
    public static void rotate(int arr[],int k) {
        int n=arr.length;
        k=n%k;
        int ans[]=new int[n];
     int j=0;
     for(int i=n-k;i<n;i++){
ans[j++]=ans[i];
     }
    }
    public static void main(String[] args) {
        int arr[]={4,9,6,7,1};

        
    }
}
