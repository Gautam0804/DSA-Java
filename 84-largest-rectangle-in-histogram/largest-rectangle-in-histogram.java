
import java.util.*;

class Solution {
    public int largestRectangleArea(int[] heights) {

        int n = heights.length;
        int maxArea = 0;

        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < n; i++) {

            while (!st.isEmpty() &&
                   heights[st.peek()] >= heights[i]) {

                int height = heights[st.pop()];

                int left = st.isEmpty() ? -1 : st.peek();
                int right = i;

                int width = right - left - 1;

                int area = height * width;

                maxArea = Math.max(maxArea, area);
            }

            st.push(i);
        }

        while (!st.isEmpty()) {

            int height = heights[st.pop()];

            int left = st.isEmpty() ? -1 : st.peek();
            int right = n;

            int width = right - left - 1;

            int area = height * width;

            maxArea = Math.max(maxArea, area);
        }

        return maxArea;
    }
}
