import java.util.*;
public class arrayprob {
    public static void main(String [] args){
        System.out.println("enter the size of array ");
        Scanner sc=new Scanner(System.in);
        int size= sc. nextInt();
        int array[]=new int[size];

        for(int i=0;i<size;i++){
            System .out .println("enter the number:");
            array[i]=sc.nextInt();
        }

        int anthrarray[]=new  int[size];

        for(int j=0;j<size;j++){
            anthrarray[j]=array[j];
            System.out.println("print the array "+j+"="+anthrarray[j]);
        }



    }
    
}
