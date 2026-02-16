public class recursion9 {
    //subsequences
    public static void subsequences(String str,int idx,String newString) {
if(idx==str.length()){
    System.err.println(newString);
    return;
}
        char currchar=str.charAt(idx);
// to be
        subsequences(str, idx+1, newString+currchar);
//not to be
subsequences(str, idx+1, newString);
        
    }
    public static void main(String[] args) {
        String pol="abc";
   subsequences(pol,0," ");
        
    }
}
