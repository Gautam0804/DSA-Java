class Solution {
    public int trap(int[] H) {
        int n = H.length;

        int left = 0;
        int right = n - 1;

        int leftMax = 0;
        int rightMax = 0;

        int totalWater = 0;

        while (left < right) {
            if (H[left] < H[right]) {
                leftMax = Math.max(leftMax, H[left]);
                totalWater += leftMax - H[left];
                left++;
            } else {
                rightMax = Math.max(rightMax, H[right]);
                totalWater += rightMax - H[right];
                right--;
            }
        }
        return totalWater;
    }
}
