class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        
        int top = 0;
        int bottom = matrix.length - 1;

        int left = 0;
        int right = matrix[0].length - 1;

        List<Integer> answer = new ArrayList<>();

        while( top <= bottom && left <= right)
        {
            for(int i=left; i<= right; i++)
            {
                answer.add(matrix[top][i]);

            }
            top++;

            for(int i=top; i<=bottom; i++)
            {
                answer.add(matrix[i][right]);
            }
            right--;

            if(top <= bottom)
            {
                for(int i=right; left<=i; i--)
                {
                    answer.add(matrix[bottom][i]);
                }
                bottom--;
            }

            if(left <= right)
            {
                for(int i=bottom; top<=i; i--)
                {
                    answer.add(matrix[i][left]);
                }
                left++;
            }

        }

        return answer;
    }
}