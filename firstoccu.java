public class firstoccu {
    static int occurence(int arr[],int si,int x,int ei){
        int fi=-1;
        while(si<ei){

            int mid=si+(ei-si)/2;
           
            if(arr[mid]==x){
                fi=mid;
                ei=mid-1;

            }
            else if(arr[mid]>x){
                ei=mid-1;
            }else{
                si=mid+1;
            }
        }
        return fi;
    }

    public static void main(String[] args) {
        
        int arr[]={1,2,3,3,4,4,4,5,6};
        int n=arr.length;
int x=3;
      System.out.println(occurence(arr, 0, x, n-1));
    }
    
}
