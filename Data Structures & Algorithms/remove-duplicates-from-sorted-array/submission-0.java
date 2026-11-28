class Solution {
    public int removeDuplicates(int[] nums) {
        int i = 0, j = 0 ;
        while (j < nums.length) {
            //Move J till a unique num is found
            if(nums[i] == nums[j]) {
                j++;
                continue;
            }
            //if Uniqe write at next position move i to newly written pos
            nums[i+1] = nums[j];
            i++;
        }
        //+1 since i marks the last unique writte element in base 0
        return i+1;
    }
}