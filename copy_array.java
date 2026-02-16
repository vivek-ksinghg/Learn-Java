import java.util.*;

public class copy_array {
    static void printArray(int [] array){
        for(int i=0;i<array.length;i++){
            System.out.print(array[i]+" ");
        }
        System.out.println();
    }


public static void main(String [] args){
    Scanner sc =new Scanner(System.in);
    int array[]={5,6,7};

System.out.println("original array");
printArray(array);

// trying to copy arr_2
int [] arr_2=array;

int arr_2[]=Arrays.copyOf(array,array.length);
System.out.println("copied array");
printArray(arr_2);

// changing the some value of arr_2

arr_2[0]=0;
arr_2[1]=0;

System.out.println("original array after changing arr_2");
printArray(array);
System.out.println("copied array after changing arr_2");
printArray(arr_2);
}

}







    

