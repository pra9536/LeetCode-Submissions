class Solution {
    public int maxFrequency(int[] nums, int k) {
        Arrays.sort(nums);
        
        int   n = nums.length;
        
        
        int max=1;
        
        long diff=0;
        
        long total=0;
        
        int left = 0;
        
        for(int i=1;i<n;i++){
            total=diff+(long)(i-left)*(nums[i]-nums[i-1]);
            
            while(left<i && total>k){
                total = total-(long)(nums[i]-nums[left]);
                left++;
            }
            
            
            diff=total;
            
            max=Math.max(max, i-left+1);
     
            
        }
        return max;
    }
}