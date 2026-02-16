import java.util.*;
public class stringadd {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        String firstname=sc.next();
        String secondname=sc.next();

        String fullname=firstname +" "+ secondname;

        System.out.println("fullname= "+fullname);
        System.out.println(fullname.length());
        //charAt

        for(int i=0;i<fullname.length();i++){
System.out.println(fullname.charAt(i));

        }
        
    }
    
}
