class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
        int m=image.length;
        int n=image[0].length;
       int[][] mat=new int[m][n];
       for(int i=0;i<m;i++){
        for(int j=n-1;j>=0;j--){
           if(image[i][j]==1){
            mat[i][n-1-j]=0;
           }
           else{
            mat[i][n-1-j]=1;
           }
        }
       } 
       return mat;
    }
}