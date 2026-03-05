package Arrays;

public class SumSubmatrix {

    // Contribution of each element technique
    // find number of matrices for an element and X ele[i][j]
    // sum all
    // start_pos = (i+1)X(j+1)
    // end_pos = (n-i)X(n-j)
    // number of matrice = start_pos X end_pos

    public int solve(int[][] A) {

        int sum = 0;
        int n = A.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                sum += (i + 1) * (j + 1) * (n - i) * (n - j) * A[i][j];
            }
        }
        return sum;
    }
}
