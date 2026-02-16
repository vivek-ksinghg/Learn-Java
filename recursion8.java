public class recursion8 {
    public static boolean []word=new boolean[26];
    public static void duplicate(String str,int idx,String newString) {

        if(idx==str.length()){
            System.out.println(newString);
            return;
        }
char currchar=str.charAt(idx);

if(word[currchar-'a']){
    duplicate(str,idx+1,newString);


}else{
    newString+=newString;
    word[currchar-'a']=true;

 duplicate(str,idx+1,newString);

}

 
    }
public static void main(String[] args) {
    String p="aadlkkjopprtr";
    duplicate(p,0," ");
}
    
}
