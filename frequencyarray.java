import java .util.*;
public class frequencyarray {
    public static int frequency(int arr[],int x){
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==x){
                count++;
            }
        }
       
        return count;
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

System.out.println("frequency of x is: "+frequency(array, x));

        
    }
}
