package Arrays;

public class Solution {

	public int maxArr(ArrayList<Integer> A) {

		int x_max = Integer.MIN_VALUE;
		int x_min = Integer.MAX_VALUE;

		int y_max = Integer.MIN_VALUE;
		int y_min = Integer.MAX_VALUE;

		for (int i = 0; i < A.size(); i++) {
			x_max = Math.max(x_max, A.get(i) - i);
			x_min = Math.min(x_min, A.get(i) - i);

			y_max = Math.max(y_max, A.get(i) + i);
			y_min = Math.min(y_min, A.get(i) + i);
		}
		return Math.max((x_max - x_min), (y_max - y_min));
	}
}
