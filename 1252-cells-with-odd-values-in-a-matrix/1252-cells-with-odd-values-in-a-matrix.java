class Solution {
    public int oddCells(int m, int n, int[][] indices) {
       int[][] matrix = new int[m][n];

       for(int i=0;i<m;i++){
        for(int j=0;j<n;j++){
            matrix[i][j]=0;
        }
       }

       int c=0;

        for(int k=0;k<indices.length;k++){
        for(int p=0;p<n;p++){
            matrix[indices[k][0]][p]++;
        }
        for(int p=0;p<m;p++){
            matrix[p][indices[k][1]]++;
        }
       }

       for(int i=0;i<m;i++){
        for(int j=0;j<n;j++){
            if(matrix[i][j]%2!=0){
                c++;
            }
        }
       }

       return c;
    }
}