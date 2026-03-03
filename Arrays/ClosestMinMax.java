package Arrays;

import java.util.ArrayList;

public class ClosestMinMax {

    public int solve(ArrayList<Integer> A) {

        int min_val = Integer.MAX_VALUE;
        int max_val = Integer.MIN_VALUE;

        int diff = Integer.MAX_VALUE;

        for (int i = 0; i < A.size(); i++) {
            min_val = Math.min(min_val, A.get(i));
            max_val = Math.max(max_val, A.get(i));
        }

        int min_idx = -1;
        int max_idx = -1;

        for (int j = 0; j < A.size(); j++) {
            if (A.get(j) == min_val) {
                min_idx = j;
            }

            if (A.get(j) == max_val) {
                max_idx = j;
            }

            if (min_idx != -1 && max_idx != -1) {
                diff = Math.min(Math.abs(max_idx - min_idx), diff);
            }
        }
        return diff + 1;
    }
}
