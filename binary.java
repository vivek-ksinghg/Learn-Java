import java .util.*;
public class binary {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System .in);

        // System.out.println("enter the size");
        // int size=sc.nextInt();
        // System.out.println("inter the binary number");
        int arr[]=new int[4];
        arr[0]=1;
        arr[1]=1;
        arr[2]=0;
        arr[3]=1;
        arr[4]=0;
        int count=0;
        
    for(int i=0;i<arr.length;i++)
            {
                if(arr[i]==1){
                    count++;
                    
        System.out.println(count);
                }
            }
    
        }

    }
    

