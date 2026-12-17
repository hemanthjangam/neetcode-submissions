class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for (String str : strs) {
            int[] anagram = new int[26];
            for (char c : str.toCharArray()) {
                anagram[c - 'a']++;
            }
            String key = Arrays.toString(anagram);
            if (map.containsKey(key)) map.get(key).add(str);
            else map.put(key, new ArrayList<>(Arrays.asList(str)));
        }

        return new ArrayList<>(map.values());
    }
}
