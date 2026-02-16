public class arrayrotate {
    public static void  rotate(int arr[],int k){
        int n=arr.length;
        k=k%n;
        int [ ] ans=new int [n];
        int j=0;
        for(int i=n-k;i<n;i++){
            ans[j++]=arr[i];
        }
        for(int i=0;i<n-k;i++){
            ans[j]=arr[i];
            j++;
        }
        for(int i=0;i<n-1;i++){
    System.out.print(ans[i]+" ");
        }
    }
    public static void main(String args[]){
        int arr[]={1,2,3,4,5,6};
        int k=2;
        rotate(arr,k);
        }

    }

