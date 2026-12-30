class Solution {
    public int maxArea(int[] height) {
      int l=0;
      int r = height.length-1;
      int m=0,p;
      while(l<r){
        int k = (r-l)*Math.min(height[l],height[r]);
        if(height[l]<height[r]){
            l++;
        }
        else{
            r--;
        }
        if(m<k){
            m=k;
        }
      }
      return m;  
    }
}