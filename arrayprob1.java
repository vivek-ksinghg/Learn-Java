import java .util.*;
public class arrayprob1 {

    public static void main(String [] args){
        Scanner sc=new Scanner(System .in);
        System.out.println("enter the size of the aray :");
        int size=sc.nextInt();
        int [] arra=new int[size];

        for(int i=0;i<size;i++){
            System.out.println("print the value of "+ i+" array");
        arra[i]=sc.nextInt();

        if(arra[i]>0){
            System.out.println("positive number:");
        }
        if(arra[i]<0){
            System.out.println(" negative number:");
        }
        if(arra[i]%2==0){
            System.out.println(" even number:");
        }
        else{
            System.out.println("odd number");
        }
    }
        

    }
}
