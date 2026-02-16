public class recursion3 {
    // reverse of string
    public static void revstring(String name,int index) {
        if(index==0){
            System.out.print(name.charAt(index));
            return;
        }
System.out.print(name.charAt(index));
        revstring(name,index-1);
        
    }
    public static void main(String[] args) {
        String n="selfbelive";
        

        revstring(n,n.length()-1);

        
    }
}
