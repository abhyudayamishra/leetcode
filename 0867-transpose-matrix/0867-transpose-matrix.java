class Solution {
    public int[][] transpose(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
     int ans[][] = new int[n][m];
     int column =0;
     for(int i=0;i<matrix.length;i++){
        int row =0;
        for(int j =0;j<matrix[i].length;j++){
            ans[row][column] = matrix[i][j];
            row++;
        }
        column++;
     }
     return ans;
    }
}