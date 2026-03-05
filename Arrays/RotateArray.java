package Arrays;

import java.util.ArrayList;

public class RotateArray {

    public void solve(ArrayList<ArrayList<Integer>> A) {
        int n = A.size();
        // break this in 2 steps : transpose the matrix and then reverse each row.

        // transpose
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                int temp = A.get(i).get(j);
                A.get(i).set(j, A.get(j).get(i));
                A.get(j).set(i, temp);
            }
        }

        // reverse each row
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n / 2; j++) {
                int temp = A.get(i).get(j);
                A.get(i).set(j, A.get(i).get(n - 1 - j));
                A.get(i).set(n - 1 - j, temp);
            }
        }
    }
}
