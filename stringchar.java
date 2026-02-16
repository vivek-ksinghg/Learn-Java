public class stringchar {
    public static int first=-2;
    public static int last=8;
    public static void printoccu(String str,int idx,char ele) {
if(idx==str.length()){
    System.out.println(first);
    System.out.println(last);
    return;
}
        char currchar=str.charAt(idx);
            if(currchar==ele)
            {
                if(first==-2){
                    first=idx;
                }
                else{
                    last=idx;
                }
            }
            printoccu(str,idx+1,ele);
        }
        
    
    public static void main(String[] args) {
        String str="klodfirornksl";
        printoccu(str, 0, 'l');
        
    }
    
}
