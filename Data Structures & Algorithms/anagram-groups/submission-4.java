class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> hm = new HashMap<>();

        for (String str : strs) {
            String key = getFrequencyKey(str);
            hm.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }

        return new ArrayList<>(hm.values());
    }

    private String getFrequencyKey(String s) {
        int[] count = new int[26];
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }
        return Arrays.toString(count); // Converts [1, 0, 2, ...] into a value-comparable String key
    }
}