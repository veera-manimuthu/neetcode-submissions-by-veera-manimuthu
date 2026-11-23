class Solution {
    public int trap(int[] height) {
        int len = height.length;
        int[] leftMax = new int[len];
        int left = 0;
        for (int i = 1; i < len; i++) {
            left = Math.max(height[i - 1], left);
            leftMax[i] = left;
        }
        int[] rightMax = new int[len];
        int right = 0;
        for (int i = len - 2; i >= 0; i--) {
            right = Math.max(height[i + 1], right);
            rightMax[i] = right;
        }
        int trap = 0;
        for (int i = 0; i < len; i++) {
            int currTrap = Math.min(leftMax[i], rightMax[i]) - height[i];
            if (currTrap > 0) {
                trap += currTrap;
            }
        }
        return trap;
    }
}
