import java.util.*;
public class lastoccurence {

    static void lastocc(int arr[],int x){
        int count=-1;
        for(int i=0;i<arr.length;i++){

            if(arr[i]==x){

                count=i;

            }

        }
        System.out.println("last occurence:"+count);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of  array");

        int size=sc.nextInt();
        int arr[]=new int[size];

        System.out.println("enter the "+size+"elements");

        for(int i=0;i<size;i++){

arr[i]=sc.nextInt();

        }
        System.out.println("enter the value of x");
int x=sc.nextInt();

        lastocc(arr, x);
    }
}
