import java.util.*; 
public class array {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of array");
        int size=sc.nextInt();
System.out.println("enter the "+size+" elements");
        int [] arr=new int[size];

        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }

        int max=0;

        for(int i= 0;i<size;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        System.out.println("maximum elements in array is:"+max);

        
    }
}
