package Queue.Assignment;

import java.util.LinkedList;
import java.util.Queue;

public class CircularTour {

    // Returns starting pump index, or -1 if the tour is not possible
    static int circularTour(int[] petrol, int[] distance) {
        int n = petrol.length;
        Queue<Integer> queue = new LinkedList<>(); // pumps in the current tour
        int surplus = 0;

        for (int step = 0; step < 2 * n; step++) {
            int idx = step % n;
            queue.add(idx);
            surplus += petrol[idx] - distance[idx];

            // petrol ran out: drop pumps from the front until surplus is fine
            while (surplus < 0 && !queue.isEmpty()) {
                int removed = queue.poll();
                surplus -= petrol[removed] - distance[removed];
            }

            if (queue.size() == n) {
                return queue.peek();
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] petrol = {4, 6, 7, 4};
        int[] distance = {6, 5, 3, 5};

        int start = circularTour(petrol, distance);
        System.out.println(start == -1
                ? "No tour possible"
                : "Start at pump index: " + start); // 1
    }
}

