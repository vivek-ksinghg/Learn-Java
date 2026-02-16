import java .util .*;
public class function {
    public static void name(String str){
        int count=0;
        for(int i=0;i<str.length();i++){
            count++;

        }
System.out.println("vivek"+count);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the name:");
        String str=sc.nextLine();
        function obj =new function();
       obj.name(str);
       name(str);

        
    }
}

  
