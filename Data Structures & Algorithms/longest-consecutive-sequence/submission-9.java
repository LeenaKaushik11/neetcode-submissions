class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> hs = new HashSet<>();
        for(int i:nums){
            hs.add(i);
        }
        int res=0;
        for(int i:hs){
            if(hs.contains(i-1)) continue;
            int temp=i;
            int count =0;
            while(hs.contains(temp)){
                count++;
                temp++;
            }
            res=Math.max(res,count);
        }
        return res;
    }
}

