class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> m = new HashMap<>();
        for (String s: strs) {
            int[] signature = new int[26];
            for (char c: s.toCharArray()) {
                signature[c-'a']++;
            }
            String signatureString = Arrays.toString(signature);
            m.putIfAbsent(signatureString, new ArrayList<String>());
            m.get(signatureString).add(s);
        }
        return new ArrayList(m.values());
    }
}
