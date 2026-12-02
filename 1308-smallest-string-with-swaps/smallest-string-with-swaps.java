
class Solution {

    public int find(int x, int[] parent) {

        if (parent[x] == x) {
            return x;
        }

        return parent[x] = find(parent[x], parent);
    }

    public void union(int x, int y, int[] parent) {

        int rootX = find(x, parent);
        int rootY = find(y, parent);

        if (rootX != rootY) {
            parent[rootX] = rootY;
        }
    }

    public String smallestStringWithSwaps(
        String s, List<List<Integer>> pairs) {

        int n = s.length();


        int[] parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        for (List<Integer> pair : pairs) {
            int a = pair.get(0);
            int b = pair.get(1);

            union(a, b, parent);
        }


        Map<Integer, PriorityQueue<Character>> map =
            new HashMap<>();

        for (int i = 0; i < n; i++) {

            int root = find(i, parent);

            map.putIfAbsent(
                root, new PriorityQueue<>());

            map.get(root).offer(s.charAt(i));
        }

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < n; i++) {

            int root = find(i, parent);

            result.append(map.get(root).poll());
        }

        return result.toString();
    }
}
