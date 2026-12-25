import java.util.*;

class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {

        Arrays.sort(intervals, (a,b)->Integer.compare(a[1], b[1]));
        
        int n = intervals.length;

        int removable = 0;
        int prev = 0;

        for(int i = 1; i < n; i++){
            if(!(intervals[i][0] >= intervals[prev][1])){
                removable++;
                continue;
            }

            prev = i;
        }

        return removable;
    }
}