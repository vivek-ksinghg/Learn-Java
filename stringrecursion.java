public class stringrecursion {

    public static void printatri(String str, char ele, int idx, String newstring) {
        if (idx == str.length()) {
            System.out.print(newstring);
            return;

        }

        char currchar = str.charAt(idx);

        if (currchar != ele) {

            newstring += currchar;

        }

        printatri(str, ele, idx + 1, newstring);

    }

    public static void main(String args[]) {

        String str = "abccd";
        char ele = 'c';

        printatri(str, ele, 0, " ");

    }

}
