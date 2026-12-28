class Solution {
    public int[][] matrixReshape(int[][] mat, int r, int c) {
        int m = mat.length;
        int n = mat[0].length;
        if(m*n != r*c){
            return mat;
        }
        int row , col;
        int[][] matrix = new int[r][c];
        for(int i = 0 ; i < m ; i++){
            for(int j = 0 ; j < n ; j++){
                int ind = i*n+j;
                row = ind/c;
                col = ind%c;

            matrix[row][col] = mat[i][j];
            }
        }
        return matrix;
    }
}