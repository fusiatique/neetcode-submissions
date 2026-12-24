class Solution {
    public int maxArea(int[] heights) {
        int left = 0, right = heights.length - 1, max = (right - left) * Math.min(heights[left], heights[right]);
        while (left < right) {
            if (heights[left] < heights[right]) {
                left++;
            } else {
                right--;
            }
            max = Math.max(max, (right - left) * (Math.min(heights[left], heights[right])));
        }
    return max;

    }
}
