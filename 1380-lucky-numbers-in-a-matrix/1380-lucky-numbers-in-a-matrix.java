class Solution {
    public List<Integer> luckyNumbers(int[][] matrix) {
        List<Integer> list = new ArrayList<>();
        int min = Integer.MAX_VALUE;
        for(int i =0;i<matrix.length;i++){
          for(int j=0;j<matrix[0].length;j++){
            int rowmin = matrix[i][j];
            int colmax = matrix[i][j];
            for(int k =0;k<matrix[0].length;k++){
                rowmin = Math.min(rowmin, matrix[i][k]);
            }
            for(int l =0;l<matrix.length;l++){
                colmax = Math.max(colmax,matrix[l][j]);
            }
            if(rowmin == matrix[i][j] && colmax == matrix[i][j]){
                list.add(matrix[i][j]);
            }
           
          }
        }
        return list;
    }
}