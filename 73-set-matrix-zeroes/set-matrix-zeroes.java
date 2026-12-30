class Solution {
    public void setZeroes(int[][] matrix) {

        int m = matrix.length;      
        int n = matrix[0].length;   

        boolean hasZeroRow = false;
        boolean hasZeroColumn = false;

        for(int j=0; j<n; j++)
        {
            if(matrix[0][j] == 0)
            {
                hasZeroRow = true;
            }
        }

        for(int i=0; i<m; i++)
        {
            if(matrix[i][0] == 0)
            {
                hasZeroColumn = true;
            }
        }

        for(int i=1; i<m; i++)
        {
            for(int j=1; j<n; j++)
            {
                if(matrix[i][j] == 0)
                {
                    matrix[i][0] = 0;
                    matrix[0][j] = 0;
                }
            }
        }

        for(int i=1; i<m; i++)
        {
            for(int j=1; j<n; j++)
            {
                if(matrix[i][0]==0 || matrix[0][j]==0)
                {
                    matrix[i][j]=0;
                }
            }
        }

        if(hasZeroRow)
        {
            for(int j=0; j<n; j++)
            {
                matrix[0][j]=0;
            }
        }

     
        if(hasZeroColumn)
        {
            for(int i=0; i<m; i++)
            {
                matrix[i][0]=0;
            }
        }
    }
}