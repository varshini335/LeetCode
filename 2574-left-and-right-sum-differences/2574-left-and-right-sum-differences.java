class Solution {
    public int[] leftRightDifference(int[] nums) {
      int[] arr = new int[nums.length];
      int[] num =new int[nums.length];
      int[] a = new int[nums.length];
      int sum=0;
      for(int i=0;i<nums.length;i++){
        arr[i]=sum;
        sum+=nums[i];
      } 
      int add=0;
      for(int j=nums.length-1;j>=0;j--){
        num[j]=add;
        add+=nums[j];
      } 
     for(int k=0;k<nums.length;k++){
        a[k]=Math.abs(num[k]-arr[k]);
     }
     return a;
    }
}