/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */
// Brute force solution; Future self please dont judge me
class Solution {
    public boolean canAttendMeetings(List<Interval> intervals) {
        for(int i =0; i < intervals.size()-1; i++){
            for(int j=i+1; j<intervals.size(); j++){
                if(Math.min(intervals.get(i).end,intervals.get(j).end)>Math.max(intervals.get(j).start,intervals.get(i).start ) ){
                    return false;
                }
            }
        }
        return true;
    }
}
