public class binarrysearch {
    static int search(int arr[],int target){
int n=arr.length;
        int st=0;
        int end=n-1;

        while(st<=end){

          int  mid=st+(end-st)/2;
          if(arr[mid]==target){
            return mid;
          }
           else if(arr[st]==arr[mid] && arr[end]==arr[mid]){
                st++;
                end--;
            }
            else if(arr[mid]<=arr[end]){
         if(arr[mid]<target && target<=arr[end]){
            st=mid+1;
        }else{
          end= mid-1;
        }
    }else{
            
            if(target>=arr[st] && target<arr[mid]){
                end=mid-1;

            }
            else{
                st=mid+1;
            }
        }
    }
        return -1;
    }
    public static void main(String[] args) {

        int arr[]={1,1,1,1,2,2,3,1,1};

        int target=12;
        System.err.println(search(arr, target));


    
}
    
}
