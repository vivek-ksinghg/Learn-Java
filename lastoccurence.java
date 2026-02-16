import java.util.*;
public class lastoccurence {
static int lastoccu=-1;
    public static void occurence(int arr[],int x){
        for(int i=0;i<arr.length;i++){
if(arr[i]==x){
lastoccu=i;
}
        }
        System.out.println("last ocuurence of x is:"+lastoccu);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
System.out.println("enter the size of the array");
int size=sc.nextInt();

int array[]=new int[size];
System.out.println("enter the "+size+" elements");

for(int i=0;i<array.length;i++){
    array[i]=sc.nextInt();
}
System.out.println("enter the x element");
int x=sc.nextInt();

occurence(array, x);

        
    }
}
        
    
