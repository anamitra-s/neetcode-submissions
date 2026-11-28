class Solution {
    public void sortColors(int[] nums) {
        int l = 0;
        int mid = 0;
        int r = nums.length - 1;
        //Loop till the point where unknown elements present
        while (mid <= r) {
            if (nums[mid] == 0) {
                swap(nums, l, mid);
                l++;
                mid++;
                continue;
            }
            if (nums[mid] == 2) {
                swap(nums, r, mid);
                r--;
                continue;
            }
            mid++;
        }
    }

    private void swap(int[] nums, int i , int j){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}