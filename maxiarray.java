class maximum {
    void arr(int array[]) {
        int ans = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] > ans) {
                ans = array[i];
           }
        }
      System.out.println(ans);
    }
}
public class maxiarray {
    public static void main(String[] args) {
        maximum obj = new maximum();
        int[] array = { 10, 3, 5, 45, 8, 61, 7 };
        obj.arr(array);
    }
}