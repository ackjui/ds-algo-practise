package Arrays;

public class SubMatricSumQueries {

    public int[] solve(int[][] A, int[] B, int[] C, int[] D, int[] E) {
        long mod = 1000000007;
        int n = A.length;
        int m = A[0].length;
        int q = B.length;

        long[][] prefixSumArray = new long[n + 1][m + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                long val = A[i - 1][j - 1];

                prefixSumArray[i][j] = val + prefixSumArray[i - 1][j] +
                        prefixSumArray[i][j - 1] - prefixSumArray[i - 1][j - 1];

                prefixSumArray[i][j] %= mod;
                prefixSumArray[i][j] = (prefixSumArray[i][j] + mod) % mod;
            }
        }

        int[] result = new int[q];

        for (int i = 0; i < q; i++) {

            int r1 = B[i];
            int c1 = C[i];
            int r2 = D[i];
            int c2 = E[i];

            long sum = prefixSumArray[r2][c2]
                    - prefixSumArray[r1 - 1][c2]
                    - prefixSumArray[r2][c1 - 1]
                    + prefixSumArray[r1 - 1][c1 - 1];

            sum %= mod;
            sum = (sum + mod) % mod;

            result[i] = (int) sum;
        }

        return result;

    }
}
