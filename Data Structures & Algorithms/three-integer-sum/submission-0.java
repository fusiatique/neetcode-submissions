class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            if (i != 0 && nums[i] == nums[i-1]) continue;
            int complement = -nums[i];
            int l = i+1;
            int r = nums.length-1;
            while (l < r) {
                if (nums[l] + nums[r] > complement) r--;
                else if (nums[l] + nums[r] < complement) l++;
                else {
                    res.add(Arrays.asList(nums[l], nums[r], nums[i]));
                    l++;
                    while (l < r && nums[l] == nums[l - 1]) l++;
                }
            }
        }
        return res;
    }
}
