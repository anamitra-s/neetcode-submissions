class Solution {
    public int subarraySum(int[] nums, int k) {
        int currSum = 0;
        int count = 0;
        HashMap<Integer, Integer> sumMap = new HashMap<Integer, Integer>();
        sumMap.put(0, 1);
        for (int num : nums) {
            currSum += num;
            //if K - currSum present in map
            if (sumMap.containsKey(currSum - k)) {
                count = count + sumMap.get(currSum - k);
            }
            sumMap.put(currSum, sumMap.getOrDefault(currSum, 0) + 1);
        }
        return count;
    }
}