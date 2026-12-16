class Solution {
    public int maxArea(int[] heights) {
        int n = heights.length;

        int left = 0;
        int right = n-1;

        int maxAmmount = 0;
        while(left<right){
            int width = right - left;
            int height = Math.min(heights[left],heights[right]);
            int area = width*height;

            maxAmmount = Math.max(maxAmmount, area);

            if(heights[left]<heights[right]){
                left++;
            }else{
                right--;
            }
        }
        return maxAmmount;
    }
}