public class backtrackng {
    public static void printpermu(String str,String permu,int idx){
        if(str.length()==0){
           System.out.println(permu);
           return ; 
        }
        for(int i=0;i<str.length();i++){
            char currchar=str.charAt(i);
            String newstring=str.substring(0, i)+str.substring(i+1);
            printpermu(newstring,permu + currchar,idx+1);
        }
    }
    public static void main(String [] args){
        String str="ABC";
        printpermu(str," ",0);         
    }    
}
