 import java.util.HashSet;
public class unoquerecursion {
    
        public static void subs(String str,int idx,String newString,HashSet<String>set){
            if(idx==str.length()){
                if(set.contains(newString));
                return;
            }
                else{
                System.out.println(newString);
                set.add(newString);
                return;
            }
    char currchar=str.charAt(idx);

    subs(str, idx+1, newString+currchar,set);

    subs(str, idx+1, newString,set);
        }
        public static void main(String args []){
            String str="abc";
            HashSet<String> set=new HashSet<>();
            subs(str, 0, "",set);
    
        }
    }

