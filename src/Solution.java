
import java.util.Arrays;

public class Solution {

    public boolean canAttendMeetings(int[][] intervals) {
        /**
         * Intervals
         * 
         * we first sort and then we check the end point of one with the start point of another.
         * If they overlap, attending all meeting is not possible.
         */
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        
        for (int i = 0; i < intervals.length - 1; i++) {
            if (intervals[i][1] > intervals[i + 1][0]) {
                return false;
            }
        }
        return true;
    }
}
