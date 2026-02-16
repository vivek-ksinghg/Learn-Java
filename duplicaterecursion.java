public class duplicaterecursion {
    public static boolean [] map=new boolean[26];
    public static void duplicate(String str,int idx,String newString){
        if(idx==str.length()){
System.out.println(newString);
return ;
        }
 char currchar=str.charAt(idx);
        if(map[currchar-'a']==true){
            duplicate(str,idx+1,newString);
        }
else{
    newString+=currchar;
    map[currchar-'a']=true;
    duplicate(str,idx+1,newString);
}
    }
    

public static void main(String args []){
    String str="avxxbff";
    duplicate(str,0," ");
}
}