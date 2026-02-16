public class mountainmatrix1 {
    static int peak(int arr[]){

        int n=arr.length;

        int st=0;
        int end=n-1;
int ans=-1;
        while(st<=end){
int mid=st+(end-st)/2;
            if(arr[mid]<arr[mid+1]){
                ans=mid+1;
                st=mid+1;
            }else{
                end=mid-1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int arr[]={2,4,10,7,3,1,0};

        System.out.println(peak(arr));

    }
}
