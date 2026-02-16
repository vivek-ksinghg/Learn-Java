public class recursionreversestr {
    public static void string(String str,int idx,String newstring){
if(idx<0){
    System.out.println(newstring);
    return;
}
         char currchar=str.charAt(idx);

         newstring+=currchar;

         string(str, idx-1, newstring);
    }

    public static void main(String args[]){
  String str="abcde";

  string(str, 4, " ");
    }
    
}
