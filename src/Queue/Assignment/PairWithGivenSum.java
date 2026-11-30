package Queue.Assignment;

import java.util.HashSet;
import java.util.Set;

public class PairWithGivenSum {

    static boolean hasPairWithSum(int[] arr, int target) {
        Set<Integer> visited = new HashSet<>();
        for (int num : arr) {
            if (visited.contains(target - num)) {
                return true;
            }
            visited.add(num);
        }
        return false;
    }

    public static void main(String[] args) {
        int[] arr = {8, 4, 2, 1, 10};
        System.out.println("Pair with sum 12 exists? " + hasPairWithSum(arr, 12)); // true (2 + 10)
        System.out.println("Pair with sum 50 exists? " + hasPairWithSum(arr, 50)); // false
    }
}
