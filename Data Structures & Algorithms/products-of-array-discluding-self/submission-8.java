class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] leftArr = new int[nums.length];
        leftArr[0] = 1;
        int leftProduct = 1;
        for (int i = 1; i < nums.length; i++) {
            leftProduct *= nums[i - 1];
            leftArr[i] = leftProduct;
        }
        int[] rightArr = new int[nums.length];
        rightArr[nums.length - 1] = 1;
        int rightProduct = 1;
        for (int i = nums.length - 2; i >= 0; i--) {
            rightProduct *= nums[i + 1];
            rightArr[i] = rightProduct;
        }
        int[] answer = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            answer[i] = leftArr[i] * rightArr[i];
        }
        return answer;
    }
}
