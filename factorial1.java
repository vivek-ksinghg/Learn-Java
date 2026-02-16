public class factorial1 {
    public static void permu(String str,String permutation){

        if(str.length()==0){
            System.out.println(permutation);
            return;
        }
        for(int i=0;i<str.length();i++){
char currchar=str.charAt(i);
String newsString=str.substring(0, i)+str.substring(i+1);
permu(newsString,permutation+currchar);

        }
    }
    
    public static void main(String[] args) {
        String str="abc";
        permu(str, " ");
                
    }
}
