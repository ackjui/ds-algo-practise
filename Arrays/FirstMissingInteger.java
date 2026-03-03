package Arrays;

public class Solution {
	public int firstMissingPositive(ArrayList<Integer> A) {

		// -5 -2 4 2 8 3 -3 1 6 9

		int i = 0;

		while (i < A.size()) {
			if (A.get(i) > 0 && A.get(i) <= A.size() && i + 1 != A.get(i)) {
				if (A.get(i) == A.get((A.get(i) - 1))) {
					i++;
					continue;
				}
				int temp = A.get(A.get(i) - 1);
				A.set(A.get(i) - 1, A.get(i));
				A.set(i, temp);
			} else {
				i++;
			}
		}

		for (int idx = 0; idx < A.size(); idx++) {
			if (idx + 1 == A.get(idx)) {
				continue;
			} else {
				return idx + 1;
			}
		}
		return A.size() + 1;
	}
}
