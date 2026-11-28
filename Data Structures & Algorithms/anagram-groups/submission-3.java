class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap();
        for (String s : strs) {
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            List<String> array = map.getOrDefault(key, new ArrayList<String>());
            array.add(s);
            map.put(key, array);
        }
        return new ArrayList<>(map.values());
    }
}
