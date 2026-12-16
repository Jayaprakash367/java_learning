
import java.util.*;

public class Sub_set_arr {
    public static void generate(int[] arr, int i, List<Integer> list) {
        if (i == arr.length) {
            System.out.println(list);
            return;
        }
        list.add(arr[i]);
        generate(arr, i + 1, list);
        list.remove(list.size() - 1);
        generate(arr, i + 1, list);
    }
    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        List<Integer> list = new ArrayList<>();
        generate(arr, 0, list);
    }
}
