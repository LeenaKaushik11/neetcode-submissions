class Solution {
    public boolean isAnagram(String s, String t) {
        //hashmap compare
        HashMap<Character, Integer> shm = new HashMap<>();
        HashMap<Character, Integer> thm = new HashMap<>();
        for(char c: s.toCharArray()){
            shm.put(c, shm.getOrDefault(c,0)+1);
        }
        for(char c: t.toCharArray()){
            thm.put(c, thm.getOrDefault(c,0)+1);
        }
        return shm.equals(thm);
    }
}
