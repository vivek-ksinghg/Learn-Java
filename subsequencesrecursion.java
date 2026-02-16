import java.util.*;

public class subsequencesrecursion {
      public static void subsquence(String str, int idx, String newString) {
        if (idx == str.length()) {
            System.out.println(newString);
            return;
        }
        char currchar = str.charAt(idx);
        subsquence(str, idx + 1, newString + currchar);
        subsquence(str, idx + 1, newString);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("enter the string");
        String s = sc.next();

        subsquence(s, 0, " ");
    }
}
