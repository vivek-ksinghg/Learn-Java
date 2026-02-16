public class binarysearch {
    public static void main(String [] args){
        int arr[]={2,4,5,7,15,20,24,45,50,77};
int low,high,search_ele,mid;

low=0;
high=10;
search_ele=60;

for(int i=0;i<high;i++){
    mid=(low+high)/2;

    if(arr[mid]==search_ele){
        System.out.println("element are found at index:"+mid);
        break;
    }
    else if(arr[mid]>search_ele){
        high=mid-1;

    }
    else if(arr[mid]<search_ele){
        low=mid+1;
    }

    else{
        System.out.println("element are not found");
    }
}

        
    }
    
}
