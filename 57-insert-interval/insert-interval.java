class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        
        ArrayList<int[]> answer = new ArrayList<>();

        int i = 0;
        int n = intervals.length;

        // Left Part
        while(i<n && intervals[i][1] < newInterval[0])
        {
            answer.add(intervals[i]);
            i++;
        }

        //Middle Part
        while(i<n && intervals[i][0] <= newInterval[1])
        {
            newInterval[0] = Math.min(newInterval[0], intervals[i][0]);
            newInterval[1] = Math.max(newInterval[1], intervals[i][1]);
            i++;
        }
        answer.add(newInterval);

        // Right Part
        while(i<n)
        {
            answer.add(intervals[i]);
            i++;
        }

        int[][] finalAnswer = new int[answer.size()][2];
        int index = 0;

        for(int[] curr : answer)
        {
            finalAnswer[index] = curr;
            index++;
        }

        return finalAnswer;

    }
}