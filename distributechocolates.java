public class distributechocolates {
static boolean isdivisionpossible(int arr[],int m,int mxchocalloe){

    int numofstudent=1;
    int choc=0;

    for(int i=0;i<arr.length;i++){
        if(arr[i]>mxchocalloe) return false;
        if(choc+arr[i]<=mxchocalloe){
            choc+=arr[i];

        }else{
            numofstudent++;
            choc=arr[i];
        }
    }
    if(numofstudent>m) return false;
    return true;
}
    static int distribute(int [] arr, int m){
        if(arr.length<m){
            return -1;
        }
        int ans=0;
    int st=1;
    int end=(int)1e9;
     while(st<=end){
        int mid=st+(end-st)/2;
        if(isdivisionpossible(arr,m,mid)){
ans=mid;
end=mid-1;
        }else{
            st=mid+1;
        }
     }
return ans;
    }
    public static void main(String[] args) {
        int arr[]={12,34,64,90};

        int n=2;

        System.out.println(distribute(arr,n));
    }
}
