import java.util.*;
public class countnumber{

    public static void greater(int arr[],int x) {
        int count=0;
        for(int i=0;i<arr.length;i++){
        if(arr[i]>x){
            count++;
        }
        }
        System.out.println("number of greatr than value of x is:"+count);
        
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
greater(array, x);

        
    }
}
        
    
