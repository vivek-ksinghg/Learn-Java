public class subsequences {
    public static void subs(String str,int idx,String newString){
        if(idx==str.length()){
            System.out.println(newString);
            return;
        }
char currchar=str.charAt(idx);
subs(str, idx+1, newString+currchar);
subs(str, idx+1, newString);
    }
    public static void main(String args []){
        String str="abc";
        subs(str, 0, " ");

    }
}
