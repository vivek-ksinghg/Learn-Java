import java.util.*;
public class arraymaximum {
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("enter the size");
    int size= sc.nextInt();

    int [] number=new int [size];
    

    for(int i=0;i<size;i++){
        number[i]=sc.nextInt();

    }
System.out.println("enter the maximum number:");
    int max=sc.nextInt();
    System.out.println("enter the minimum number:");
    int min=sc.nextInt();
for(int i=0;i<size;i++)
{
    if(number[i]==max){
        System.out.println("maximum number in the array: "+number[i]);

    }
    else if(number[i]==min)
    {
        System.out.println("minimum number in the array: "+number[i]);
    }

}



}
    
}
