class Solution {
    public int trap(int[] height) {
        if (height.length == 0) return 0;

        int l = 0, r = height.length - 1;
        
        // the walls
        int leftMax = height[l];
        int rightMax = height[r];

        int trapped = 0;

        // until all columns are explored
        while (l < r) {
            // left wall is smaller
            if (leftMax < rightMax) {
                l++;
                // check whether the new column is taller
                leftMax = Math.max(leftMax, height[l]);
                // if it's taller, then no water is trapped. If it's less tall, water above it is trapped to the height of the leftMax
                trapped += leftMax - height[l];
            } else {
                // same idea, but since right wall is limiting factor, look at right pointer
                r--;
                rightMax = Math.max(rightMax, height[r]);
                trapped += rightMax- height[r];
            }
        }
        return trapped;
    }
}
