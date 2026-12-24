class Solution {
    public int trap(int[] height) {
        return trapRecursive(height, 0, height.length-1);
    }

    public int trapRecursive(int[] height, int left, int right) {
        if (right - left <= 1) return 0;
        int max1 = -1, max2 = -1, maxIndex1 = -1, maxIndex2 = -1;
        for (int i = left; i <= right; i++) {
            if (height[i] > max1) {
                max2 = max1;
                maxIndex2 = maxIndex1;
                max1 = height[i];
                maxIndex1 = i;
            } else if (height[i] > max2) {
                max2 = height[i];
                maxIndex2 = i;
            }
        }
        int leftPillar = Math.min(maxIndex1, maxIndex2);
        int rightPillar = Math.max(maxIndex1, maxIndex2);
        int newAdded = 0;
        for (int i = leftPillar+1; i < rightPillar; i++) {
            newAdded += max2 - height[i];
        }
        newAdded += trapRecursive(height, left, leftPillar);
        newAdded += trapRecursive(height, rightPillar, right);
        return newAdded;
    }
}
