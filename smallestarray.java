import java.util.*;
public class smallestarray {
    public static int [] smallandlargest(int arr[]) {

        Arrays.sort(arr);
        int []ans={arr[0],arr[arr.length-1]};
      return ans;
        
    }
    public static void main(String[] args) {
Scanner sc=new Scanner(System .in);

System.out.println("enter the size of the array");
int size=sc.nextInt();

int array[]=new int[size];
System.out.println("enter the "+size+" elements");

for(int i=0;i<array.length;i++){
    array[i]=sc.nextInt();
}
// out.println("enter the x element");
// Systemint x=sc.nextInt();
 int [] ans=smallandlargest(array) ;
 System.out.println("smallest:"+ans[0]);
 System.out.println("largest:"+ans[1]);
        
    }
}
        
    

