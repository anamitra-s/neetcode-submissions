class Solution {
    public String longestCommonPrefix(String[] strs) {
        String result = "";
        for (int i = 0; i < strs[0].length(); i++) {
            int count = 0 ;
            for (String s: strs) {
                if (s.length() > i) {
                    if (s.charAt(i) == strs[0].charAt(i)) {
                    count++;
                    }
                } else {
                    break;
                }
                
            }
            if (count == strs.length) {
                result+=strs[0].charAt(i);
            } else {
                break;
            }
        }
        return result;
    }
}