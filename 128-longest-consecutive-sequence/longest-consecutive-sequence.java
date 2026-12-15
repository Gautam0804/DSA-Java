class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> st = new HashSet<>();
        int maxLength = 0;

        for (int num : nums) {
            st.add(num);
        }
        for (int num : st) {
            if (!st.contains(num - 1)) {
                int currentNum = num;
                int currentLength = 1;

                while (st.contains(currentNum + 1)) {
                    currentNum++;
                    currentLength++;
                }
                maxLength = Math.max(maxLength, currentLength);
            }
        }
        return maxLength;
    }
}