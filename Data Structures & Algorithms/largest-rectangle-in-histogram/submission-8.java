class Solution {
    public int largestRectangleArea(int[] heights) {
        int maxArea = 0;
        Stack<int[]> stack = new Stack<>();
        for (int i = 0; i < heights.length; i++) {
            int start = i;
            while (!stack.isEmpty() && stack.peek()[1] > heights[i]) {
                int[] pop = stack.pop();
                int h = pop[1];
                maxArea = Math.max(maxArea, h * (i - pop[0]));
                start = pop[0];
            }
            stack.push(new int[] {start, heights[i]});
        }
        for (int[] pop : stack) {
            maxArea = Math.max(maxArea, pop[1] * (heights.length - pop[0]));
        }
        return maxArea;
    }
}
