public class loverecursion {
    public static void name(String str,int idx,char ele,int count,String newString){
        if(idx==str.length()){
            for(int i=0;i<count;i++){
                newString+=ele;
            }
            System.out.println(newString);
            return ;
        }
        char currchar=str.charAt(idx);
        if(currchar==ele)
        {
            count++;
        }
        else{
newString+=currchar;
        }
        name(str, idx+1, ele, count, newString);
    }
    public static void main(String [] args){
        String str="xcfgxux";
        name(str,0,'x',0,"");


    }
}
