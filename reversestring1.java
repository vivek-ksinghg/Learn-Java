public class reversestring1 {

    public static void reverse(String str,int idx,String newString) {
    if(idx<0){
    System.out.println(newString);
    return;

}
        char ch=str.charAt(idx);
        reverse(str, idx-1, newString+ch);
        
    }
    public static void main(String[] args) {
        String str="abcd";

        int n=str.length();
reverse(str, n-1, " ");

    }
}
