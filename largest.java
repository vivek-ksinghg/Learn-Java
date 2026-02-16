import java .util.*;
public class largest {

    public static void main(String [] args){
System.out.println("enter the size of array:");
Scanner sc=new Scanner(System.in);
int size=sc.nextInt();
int arra[]= new  int[size];

for(int i=0;i<size;i++){
    arra[i]=sc.nextInt();
}
int newarray[]=new int[(size/2)];
System.out.println("print the value of array in newarray :" );
for(int j=0;j<size/2;j++){
    newarray[j]=arra[j];
    System.out.print( newarray[j]+" ");
}
System.out.println();
int newarray1[]=new int[size/2];
System.out.println("print the value of array in newarray1 :");
for(int z=size/2;z<size;z++){
    newarray1[z]=arra[z];
    System.out.print(newarray1[z]+" ");

}


}
}
