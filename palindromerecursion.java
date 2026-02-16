import java.util.Scanner;

public class palindromerecursion {

    public static String reverse(String str,int idx){
        if(idx==str.length()){
            return "";
        }

        String smallans=reverse(str,idx+1);

        return smallans+str.charAt(idx);

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("enter the string:");
        String str=sc.next();

    
        String rev=reverse(str, 0);
        if(rev.equals(str)){
            System.out.printf("%s pallindrome",str);
        }else{
            System.out.printf("%s is not palindrome",str);
        }

        
    }
}
