public class reversestring {
    public static void revstring(String str,int idx,String newString) {
if(idx==0){
    newString=newString+str.charAt(idx);
    System.out.println(newString);
    return;
}
        char currchar=str.charAt(idx);
      newString=  newString+currchar;
        revstring(str,idx-1,newString);  
    }
    public static void main(String[] args) {

        String str="abcd";

        revstring(str,str.length()-1," ");
        
    }
    
}
