class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length;
        int number = 0;
        int frequency = 0;

        for(int i=0;i<n;i++){
            if(frequency == 0){
                number = nums[i];
            }
             if(nums[i] == number){
                frequency++;
            }else{
                frequency--;
            }
        }
return number;
    }
}