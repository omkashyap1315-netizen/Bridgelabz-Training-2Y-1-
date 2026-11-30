package Queue.Assignment;

import java.util.HashSet;
import java.util.Set;

public class LongestConsecutiveSequence {

    static int longestConsecutive(int[] arr) {
        Set<Integer> set = new HashSet<>();
        for (int num : arr) set.add(num);

        int longest = 0;
        for (int num : set) {
            // start counting only from the beginning of a sequence
            if (!set.contains(num - 1)) {
                int current = num;
                int length = 1;
                while (set.contains(current + 1)) {
                    current++;
                    length++;
                }
                longest = Math.max(longest, length);
            }
        }
        return longest;
    }

    public static void main(String[] args) {
        int[] arr = {100, 4, 200, 1, 3, 2};
        System.out.println("Longest consecutive length: " + longestConsecutive(arr)); // 4 (1,2,3,4)
    }
}
