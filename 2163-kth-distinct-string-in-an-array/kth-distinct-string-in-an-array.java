class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;
        int ans = 0;
        int frequency = 0;

        for (int i = 0; i < n; i++) {
            frequency = 0;
            for (int j = 0; j < n; j++) {
                if (arr[i].equals(arr[j])) {
                    frequency++;
                }
            }
            if (frequency == 1) {
                ans++;
            }
            if (ans == k) {
                return arr[i];
            }

        }
        return "";
    }
}