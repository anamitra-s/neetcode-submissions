class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int valueA = 0;
        int countA = 0;
        int valueB = 0;
        int countB = 0;
        for (int num : nums) {
            if (num == valueA) {
                countA++;
            }
            else if (num == valueB) {
                countB++;
            }
            else if (countA == 0) {
                valueA = num;
                countA = 1;
            }
            else if (countB == 0) {
                valueB = num;
                countB = 1;
            }
            else {
                countA--;
                countB--;
            }
        }
        
        countA = 0;
        countB = 0;
        for (int num :  nums) {
            if (valueA == num) {
                countA++;
            } else if (valueB == num) {
                countB++;
            }
        }
        int threshold = nums.length/3;
        List<Integer> result = new ArrayList<>();
        if (countA > threshold) {
            result.add(valueA);
        }
        if (countB > threshold) {
            result.add(valueB);
        }

        return result;
    }
}