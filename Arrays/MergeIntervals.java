package Arrays;

import java.util.ArrayList;

public class MergeIntervals {
	public ArrayList<Interval> insert(ArrayList<Interval> intervals, Interval newInterval) {

		if (intervals == null) {
			intervals = new ArrayList<>();
			intervals.add(newInterval);
			return intervals;
		} else if (intervals.size() == 0) {
			intervals.add(newInterval);
			return intervals;
		}

		int idx = 0;
		while (idx < intervals.size()) {
			if (newInterval.start > intervals.get(idx).end) {
				idx++;
				continue;
			} else if (newInterval.end < intervals.get(idx).start) {
				intervals.add(idx, newInterval);
				break;
			} else {
				newInterval.start = Math.min(newInterval.start, intervals.get(idx).start);
				newInterval.end = Math.max(newInterval.end, intervals.get(idx).end); 
				intervals.remove(idx);
		}

		if (idx == intervals.size()) {
			intervals.add(newInterval);
		}

		return intervals;

	}
}
