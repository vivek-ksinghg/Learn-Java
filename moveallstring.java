public class moveallstring {
    public static void moveall(String str,int idx,char ele,String newString) {
if(idx==str.length()){
    for(int i=1;i<=3;i++){
        newString+='x';
    System.out.println(newString);
    }
   // System.out.println(S);
    //System.out.println(S+newString);
    return;
}


        char currchar=str.charAt(idx);
        if(currchar!=ele){
            newString+=currchar;

        }
        moveall(str,idx+1,ele,newString);
        
    }
    public static void main(String [] args){
        String str="axbcxxd";
        moveall(str,0,'x'," ");

    }
}
