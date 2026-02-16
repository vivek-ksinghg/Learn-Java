public class occurance {
    public static int first=-1;
    public static int last=-1;
    public static void occu(String str,int idx,char ele){
        if(idx==str.length()){
            last=idx;
            System.out.println("first occurence of:"+first);
            System.out.println("last occurence of:"+last);
            return;
        }
        int currchar=str.charAt(idx);
        if(currchar==ele){
         if (first==-1){
            first=idx;
        }
        else{
            last=idx;
        }
    }
        occu(str,idx+1,ele);
    
       

    }
       public static void main(String []args){
        String str="avgyfdsza";

        occu(str, 0, 'a');


    }
    
}
