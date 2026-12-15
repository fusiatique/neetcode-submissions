class Solution {
    public int[] productExceptSelf(int[] nums) {
        int l = nums.length;
        int[] output = new int[l];
        int sum = 1;

        // check for zeros
        List<Integer> zeroIndices = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                zeroIndices.add(i);
                continue;
            }
            sum = sum * nums[i];
        }
        
        // if there are more than 1 zeros, everything will be 0
        if (zeroIndices.size() >= 2) {
            for (int i = 0; i < nums.length; i++) {
                output[i] = 0;
            }
            return output;
        } 

        int[] prefix = new int[l];
        int prefixSum = 1;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                for (int j = 0; j < nums.length; j++) {
                        output[j] = 0;
                }
                output[i] = sum;
                return output;
            }
            prefix[i] = prefixSum;
            prefixSum = prefixSum * nums[i];
        }

        int[] suffix = new int[l];
        int suffixSum = 1;
        for (int j = l-1; j > -1; j--) {
            suffix[j] = suffixSum;
            suffixSum = suffixSum * nums[j];
        }

        for (int k = 0; k < l; k++) {
            output[k] = prefix[k] * suffix[k];
        }
        return output;

    }
}  
