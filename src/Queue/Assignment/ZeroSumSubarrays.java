package Queue.Assignment;

import java.util.*;

public class ZeroSumSubarrays {

    // Returns list of {startIndex, endIndex}
    static List<int[]> zeroSumSubarrays(int[] arr) {
        List<int[]> result = new ArrayList<>();
        // cumulative sum -> indices where this sum occurred
        Map<Integer, List<Integer>> map = new HashMap<>();
        map.computeIfAbsent(0, k -> new ArrayList<>()).add(-1); // sum 0 before array starts

        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            if (map.containsKey(sum)) {
                // every earlier index with the same sum gives a zero-sum subarray
                for (int start : map.get(sum)) {
                    result.add(new int[]{start + 1, i});
                }
            }
            map.computeIfAbsent(sum, k -> new ArrayList<>()).add(i);
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = {6, 3, -1, -3, 4, -2, 2, 4, 6, -12, -7};
        System.out.println("Array: " + Arrays.toString(arr));
        for (int[] r : zeroSumSubarrays(arr)) {
            System.out.println("Subarray from index " + r[0] + " to " + r[1]);
        }
    }
}
