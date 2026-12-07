class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<Map<Character, Integer>, List<String>> m = new HashMap<>();
        for (String s: strs) {
            Map<Character, Integer> stringMap = new HashMap<>();
            for (char c: s.toCharArray()) {
                stringMap.put(c, stringMap.getOrDefault(c, 0)+1);
            }
            List<String> toAdd = m.getOrDefault(stringMap, new ArrayList<String>());
            toAdd.add(s);
            m.put(stringMap, toAdd);
        }
        return new ArrayList(m.values());
    }
}
