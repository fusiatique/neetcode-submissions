class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] output = new int[nums.length];

        // check for zeros
        List<Integer> zeroIndices = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) zeroIndices.add(i);
        }
        
        if (zeroIndices.size() >= 2) {
            for (int i = 0; i < nums.length; i++) {
                output[i] = 0;
            }
            return output;
        } else {
            int sum = 1;
            for (int i: nums) {
                if (i == 0) continue;
                sum = sum * i;
            }
            for (int i = 0; i < nums.length; i++) {
                if (nums[i] == 0) {
                    for (int j = 0; j < nums.length; j++) {
                        output[j] = 0;
                    }
                    output[i] = sum;
                    return output;
                }
                output[i] = sum / nums[i];
            }
            return output;
        }

        
    }
}  
