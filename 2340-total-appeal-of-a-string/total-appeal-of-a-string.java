
class Solution {
    public long appealSum(String s) {

        int[] last = new int[26];
        Arrays.fill(last, -1);

        long ans = 0;
        long curr = 0;

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);
            int idx = ch - 'a';

            curr += i - last[idx];

            last[idx] = i;

            ans += curr;
        }

        return ans;
    }
}
