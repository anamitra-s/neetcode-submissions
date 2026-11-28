class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        int l = 0;
        int r = l+1;
        while (r < nums.length) {
            while (r - l <= k && r < nums.length) {
               if (nums[r] == nums[l]) {
                return true;
               } 
               r++;
            }
            l++;
            r = l+1;
        }
        return false;
    }
}