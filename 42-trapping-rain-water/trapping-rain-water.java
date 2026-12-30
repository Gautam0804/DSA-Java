class Solution {
    public int trap(int[] H) {

        int n = H.length;

        if (n == 0) return 0;

        int[] leftMax = new int[n];
        int[] rightMax = new int[n];

        int maxWater = 0;

        leftMax[0] = H[0];

        for (int i = 1; i < n; i++) {
            leftMax[i] = Math.max(leftMax[i-1], H[i]);
        }

        rightMax[n-1] = H[n-1];

        for (int i = n-2; i >= 0; i--) {
            rightMax[i] = Math.max(rightMax[i+1], H[i]);
        }

        for (int i = 0; i < n; i++) {
            maxWater += Math.min(leftMax[i], rightMax[i]) - H[i];
        }

        return maxWater;
    }
}