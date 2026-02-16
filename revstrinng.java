public class revstrinng {
    static public void revstring(String str, int idx, String newString) {
         
        if (idx == 0) {
          newString=  newString+str.charAt(idx);
            System.out.println("reverse of string is:" + newString);
            return;
        }
        char currchar = str.charAt(idx);
        newString = newString + currchar;
        revstring(str, idx - 1, newString);

    }

    static public void main(String[] args) {
        String str = "abc";
        revstring(str, 2, "");

    }

}
