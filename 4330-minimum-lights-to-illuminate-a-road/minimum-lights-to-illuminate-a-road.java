// class Solution {
//     public int minLights(int[] lights) {
//         int n = lights.length;
//         int ans = 0;

//         int[] diff = new int[n + 1];

//         for (int i = 0; i < n; i++) {
//             int v = lights[i];

//             if (v > 0) {
//                 int left = Math.max(0, i - v);
//                 int right = Math.min(n - 1, i + v);

//                 diff[left]++;

//                 if (right + 1 < n) {
//                     diff[right + 1]--;
//                 }
//             }
//         }

//         boolean[] illuminated = new boolean[n];
//         int active = 0;

//         for (int i = 0; i < n; i++) {
//             active += diff[i];
//             illuminated[i] = active > 0;
//         }

//         int i = 0;

//         while (i < n) {

//             if (illuminated[i]) {
//                 i++;
//             } 
//             else {
//                 ans++;
//                 i = Math.min(n, i + 3);
//             }
//         }

//         return ans;
//     }
// }


class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int v = lights[i];

            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        int active = 0;
        int count = 0;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            active += diff[i];

            if (active == 0) {
                count++;
            } else {
                ans += (count + 2) / 3;
                count = 0;
            }
        }

        ans += (count + 2) / 3;

        return ans;
    }
}
