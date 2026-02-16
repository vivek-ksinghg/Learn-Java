public class stringbuilder{
    public static void main(String[] args) {
        
        StringBuilder sb=new StringBuilder("ramsita");
        System.out.println(sb);
//only print the specfic character of string
     //   System.out.println(sb.charAt(0));

        //replace the any character of string with any character
        // sb.setCharAt(0,'y');
        // System.out.println(sb);

 //add the any character at any place of  string
        // sb.insert(2,'K');
        //  System.out.println(sb);

//         //delete the character of string
        // sb.deleteCharAt(1);
        //  System.out.println(sb);

//          sb.delete(1,3);
// System.out.println(sb);

sb.reverse();
System.out.println(sb);
//      //   append the character(add the charcter at last)

//         StringBuilder sc=new StringBuilder("k");
//         sc.append("o");
//         sc.append("m");
//         sc.append("a");
//         sc.append("l");
//         System.out.println(sc);
//         System.out.println(sc.length());
    }

}
