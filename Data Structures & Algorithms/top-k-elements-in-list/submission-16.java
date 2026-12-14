class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        for(int n: nums){
            hm.put(n, hm.getOrDefault(n, 0)+1);
        }
        List<Integer>[] bucket = new List[10000];
        // ❌ BUG: Hardcoded size 10000 fails if frequency > 9999 (max frequency can equal nums.length).
        // ✅ FIX: List<Integer>[] bucket = new List[nums.length + 1];
        for(Map.Entry<Integer, Integer> n: hm.entrySet()){
        // ❌ BUG: Invalid type syntax; entry type is Map.Entry<Integer, Integer>.
        // ✅ FIX: for (Map.Entry<Integer, Integer> n : hm.entrySet()) {
            if(bucket[n.getValue()] == null) { 
            // ❌ BUG: Map.Entry has no .value() method.
            // ✅ FIX: if (bucket[n.getValue()] == null) {
                bucket[n.getValue()] = new ArrayList();
                // ❌ BUG: No .value() method.
                // ✅ FIX: bucket[n.getValue()] = new ArrayList<>();
            }
            bucket[n.getValue()].add(n.getKey());
            // ❌ BUG: Map.Entry has no .value() or .key() methods.
            // ✅ FIX: bucket[n.getValue()].add(n.getKey());
        }
        int[] res = new int[k];
        int c=0;
        for(int i =9999;i>=0;i--){
        // ❌ BUG: Hardcoded 9999 instead of the bucket's last index.
        // ✅ FIX: for (int i = bucket.length - 1; i >= 0 && c < k; i--) {
            if(c == k) break;
            // ❌ BUG: res.length is always k; breaks immediately and returns all 0s.
            // ✅ FIX: if (c == k) break;
            if (bucket[i] != null) { for (int num : bucket[i]) { if (c == k) break; res[c++] = num;
            // ❌ BUG: int[] has no .addAll() method, and the closing '}' for this if-block is missing.
            // ✅ FIX: if (bucket[i] != null) { for (int num : bucket[i]) { if (c == k) break; res[c++] = num; } }
        }}}
        return res;
    }
}
