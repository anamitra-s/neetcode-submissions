class Solution {
    public int maxArea(int[] heights) {
        int maxwater = 0;
        int currwater =0;
        int l = 0;
        int r = heights.length -1;
        while (l < r) {
            currwater = (r - l)*Math.min(heights[l],heights[r]);
            maxwater = Math.max(currwater, maxwater);
            if (heights[l] < heights[r]) {
                l++;
            } else {
                r--;
            }
        }
        return maxwater;
    }
}
