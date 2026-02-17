public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        /**
         * Given an array of meeting time interval objects consisting of start and end times [[start_1,end_1],[start_2,end_2],...] (start_i < end_i), determine if a person could add all meetings to their schedule without any conflicts.
        
        Note: (0,8),(8,10) is not considered a conflict at 8
        
        Example 1:
        
        Input: intervals = [(0,30),(5,10),(15,20)]
        
        Output: false
        Explanation:
        
        (0,30) and (5,10) will conflict
        (0,30) and (15,20) will conflict
        Example 2:
        
        Input: intervals = [(5,8),(9,15)]
        
        Output: true
         */
        int[][] intervals = { { 0, 30 }, { 5, 10 }, { 15, 20 } };
        Solution solution = new Solution();
        boolean result = solution.canAttendMeetings(intervals);
        System.out.println("For the input constrcuted above, we the user attend all meetings: "+result);
    }
}
