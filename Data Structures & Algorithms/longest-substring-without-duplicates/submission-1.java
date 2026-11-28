class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left = 0;
        int maxlength = 0;
        HashSet<Character> map = new HashSet<Character>();
        for (int r = 0; r < s.length(); r++) {
            while (map.contains(s.charAt(r))) {
                map.remove(s.charAt(left));
                left++;
            }
            map.add(s.charAt(r));
            maxlength = Math.max(maxlength, map.size());
        }
        return maxlength;
    }
}
