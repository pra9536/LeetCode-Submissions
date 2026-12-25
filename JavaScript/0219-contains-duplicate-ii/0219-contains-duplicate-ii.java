class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        if(k==0) return false;
        HashSet<Integer> set = new HashSet<>();
        int n = nums.length;
        
        for(int i = 0; i<Math.min(k,n); i++) {
            
          if(set.contains(nums[i])) return true;
          set.add(nums[i]);
    }
    
    int left=0;
    
    for(int i=k; i<n;i++){
      if(set.contains(nums[i])) return true;
      set.remove(nums[left++]);
      set.add(nums[i]);
    }
 return false;
 }   
}