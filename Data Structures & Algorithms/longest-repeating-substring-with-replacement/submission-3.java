class Solution {
    public int characterReplacement(String s, int k) {
        int l = 0;
        int maxF = 0;
        int maxC = 0;
        HashMap<Character, Integer> map = new HashMap<Character, Integer>();
        for (int r = 0; r < s.length(); r++) {
            //For current Char calculate max frequency 
            map.put(s.charAt(r), map.getOrDefault(s.charAt(r), 0) + 1);
            maxF = Math.max(maxF, map.getOrDefault(s.charAt(r), 0));
            //If its invalid for current char update the window
            if (r - l + 1 - maxF > k) {
                map.put(s.charAt(l), map.getOrDefault(s.charAt(l), 0) - 1);
                l++;
            }
            //Calc max lenght
            maxC = r - l +1;
        }
        return maxC;
    }
}
