class Solution {
    public int trap(int[] height) {
        if (height.length == 0) return 0;

        int res = 0;
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < height.length; i++) {
            // for each index, if there are things on the stack (lower than current), calculate the trapped water and add. Repeat until the top of stack meets something higher or reached the end
            while (!stack.isEmpty() && height[i] >= height[stack.peek()]) {
                // process the columns left of the current item (right wall)
                int mid = height[stack.pop()];
                if (!stack.isEmpty()) {
                    int right = height[i];
                    int left = height[stack.peek()];
                    int h = Math.min(left, right) - mid;
                    int w = i - stack.peek() - 1;
                    res += h * w;
                }
            }
            stack.push(i);
        }

        return res;
    }
}
