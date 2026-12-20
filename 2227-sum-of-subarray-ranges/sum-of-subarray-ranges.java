class Solution {

    public long subArrayRanges(int[] nums) {

        return sumOfMax(nums) - sumOfMin(nums);
    }

    private long sumOfMax(int[] nums) {

        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        int[] st = new int[n];
        int top = -1;

        for(int i = 0; i < n; i++) {

            while(top >= 0 && nums[st[top]] <= nums[i]) {
                top--;
            }

            left[i] = top == -1 ? i + 1 : i - st[top];

            st[++top] = i;
        }

        top = -1;

        for(int i = n - 1; i >= 0; i--) {

            while(top >= 0 && nums[st[top]] < nums[i]) {
                top--;
            }

            right[i] = top == -1 ? n - i : st[top] - i;

            st[++top] = i;
        }

        long sum = 0;

        for(int i = 0; i < n; i++) {

            sum += (long) nums[i] * left[i] * right[i];
        }

        return sum;
    }

    private long sumOfMin(int[] nums) {

        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        int[] st = new int[n];
        int top = -1;

        for(int i = 0; i < n; i++) {

            while(top >= 0 && nums[st[top]] >= nums[i]) {
                top--;
            }

            left[i] = top == -1 ? i + 1 : i - st[top];

            st[++top] = i;
        }

        top = -1;

        for(int i = n - 1; i >= 0; i--) {

            while(top >= 0 && nums[st[top]] > nums[i]) {
                top--;
            }

            right[i] = top == -1 ? n - i : st[top] - i;

            st[++top] = i;
        }

        long sum = 0;

        for(int i = 0; i < n; i++) {

            sum += (long) nums[i] * left[i] * right[i];
        }

        return sum;
    }
}