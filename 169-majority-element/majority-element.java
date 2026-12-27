class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        int ans = 0;
        for(int i=0;i<n;i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0)+1);

            if(map.get(nums[i]) > n/2){
                return nums[i];
            }
        }
return -1;
//         int number = 0;
//         int frequency = 0;

//         for(int i=0;i<n;i++){
//             if(frequency == 0){
//                 number = nums[i];
//             }
//              if(nums[i] == number){
//                 frequency++;
//             }else{
//                 frequency--;
//             }
//         }
// return number;
    }
}