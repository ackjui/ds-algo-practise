package Arrays;

import java.util.List;

public class RainWaterTrapped {

    public int trap(final List<Integer> A) {

        // Here element at each index contributes to the answer because just calculate
        // how much
        // each idx stores water and add.
        // water at each idx = min(LEFTmax, RIGHTmax) - A[i]
        // LEFTmax = max(LEFTmaxi-1, A[i]), for all i < size-1
        // A[0], i = 0
        // Rightmax = max(Rightmaxi+1, A[i]), for all i > 0
        // A[n-1], i = n-1

        int[] leftMax = new int[A.size()];
        int[] rightMax = new int[A.size()];

        int sol = 0;

        leftMax[0] = A.get(0);
        rightMax[A.size() - 1] = A.get(A.size() - 1);

        if (A.size() <= 1) {
            return sol;
        }

        for (int i = 1; i < A.size() - 1; i++) {
            leftMax[i] = Math.max(leftMax[i - 1], A.get(i));
        }

        for (int j = A.size() - 2; j >= 0; j--) {
            rightMax[j] = Math.max(rightMax[j + 1], A.get(j));
        }

        for (int k = 0; k < A.size(); k++) {
            sol += Math.max(Math.min(leftMax[k], rightMax[k]) - A.get(k), 0);
        }

        return sol;
    }
}
