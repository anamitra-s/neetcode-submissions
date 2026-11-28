class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> anagramGroup = new HashMap<String, List<String>>();
        for (String s : strs) {
            //Creating Signature with sort will ne nlogn where n is longest string
            //Here its n as just array traversal is reuired to create signature
            int[] stringSignature = new int[26];
            for (char c : s.toCharArray()) {
                stringSignature[c - 'a']++ ;
            }
            String key = Arrays.toString(stringSignature);
            if (!anagramGroup.containsKey(key)) {
                anagramGroup.put(key, new ArrayList<String>());
            }
            anagramGroup.get(key).add(s);
        }
    List<List<String>> result = new ArrayList<>(anagramGroup.values());
        return result;
    }
}
