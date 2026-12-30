class Solution {
    public int[] maxKDistinct(int[] nums, int k) {
      int[] arr = new int[k];
      HashSet<Integer> set = new HashSet<>();
      Arrays.sort(nums);
      for(int i=0;i<nums.length;i++) {
       set.add(nums[i]);
     }
      Arrays.sort(nums);
      int p=0;
      for(int j=nums.length-1;j>=0;j--){
        if(set.contains(nums[j])){
            arr[p]=nums[j];
            set.remove(nums[j]);
            p++;
        }
        if(p==k){
            break;
        }
      }
      return Arrays.copyOf(arr,p);
    }
}