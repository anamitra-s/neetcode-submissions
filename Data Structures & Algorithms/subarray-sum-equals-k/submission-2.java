class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0,1);
        int runningSum = 0;
        int count = 0;
        for (int num : nums) {
            runningSum = runningSum + num;
            if (map.containsKey(runningSum - k)) {
                count = count + map.get(runningSum - k);
            }
            map.put(runningSum, map.getOrDefault(runningSum, 0) + 1);
        }
        return count;
    }
}