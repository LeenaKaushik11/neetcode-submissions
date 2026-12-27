class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        int cur = 0;
        List<List<Integer>> res = new ArrayList<>();
        while (cur < nums.length) {
            if (nums[cur] > 0)
                break;
            int l = cur + 1;
            int r = nums.length - 1;
            while (l < r) {
                int sum = nums[cur] + nums[l] + nums[r];
                if (sum == 0) {
                    res.add(new ArrayList<>(List.of(nums[cur], nums[l], nums[r])));
                    l++;
                    while (l < nums.length && nums[l] == nums[l - 1]) l++;
                    r--;
                    while (r > 0 && nums[r] == nums[r + 1]) r--;
                } else if (sum > 0) {
                    while (l < r && (nums[cur] + nums[l] + nums[r] > 0)) r--;
                } else {
                    while (l < r && (nums[cur] + nums[l] + nums[r] < 0)) l++;
                }
            }
            cur++;
            while (cur < nums.length && nums[cur] == nums[cur - 1]) cur++;
        }
        return res;
    }
}
