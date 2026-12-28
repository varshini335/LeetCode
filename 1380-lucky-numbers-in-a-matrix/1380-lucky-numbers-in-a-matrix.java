class Solution {
    public List<Integer> luckyNumbers(int[][] matrix) {
       List<Integer> a = new ArrayList<>();
       int m = matrix.length;
       int n = matrix[0].length; 
       
       for(int i = 0 ; i < m ; i++){
       int r_min = matrix[i][0];
       for(int j = 0 ; j < n ; j++){
        if(r_min > matrix[i][j]){
            r_min = matrix[i][j];
        }
       }
       
    for(int k = 0 ; k < n ; k++){
       int c_max = matrix[0][k];
       for(int j = 0 ; j < m ; j++){
        if(c_max < matrix[j][k]){
            c_max = matrix[j][k];
        }
       }
        if(c_max == r_min){
        a.add(c_max);
       }
    }
       }
       return a;
    }
}