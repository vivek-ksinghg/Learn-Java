public class firstlastoccurence {
      public static int last =-1;
    public static int first=-1;
     public static void lastoccu(String str,int idx, char ele){
if(idx==str.length()){
    System.out.println("last occurence:"+last);
    System.out.println("first occurrence:"+first);

    return ;
}
        char currchar=str.charAt(idx);

        if(currchar==ele){
            if(first==-1){
                first=idx;
                
            }else{
                last=idx;
            }
        }
        lastoccu(str,idx+1,ele);
     }
     public static void main(String[] args) {
        String str="abaacdaefaah";
char ele='a';
        lastoccu(str,0,ele); 
     }
    
}
