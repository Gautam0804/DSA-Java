
import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> indegree = new HashMap<>();
        Map<Integer, Integer> outdegree = new HashMap<>();


        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];

            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).addLast(v);

            outdegree.put(u, outdegree.getOrDefault(u, 0) + 1);
            indegree.put(v, indegree.getOrDefault(v, 0) + 1);
        }

        int start = pairs[0][0];

        for (int node : outdegree.keySet()) {
            int out = outdegree.getOrDefault(node, 0);
            int in = indegree.getOrDefault(node, 0);

            if (out - in == 1) {
                start = node;
                break;
            }
        }

        Stack<Integer> stack = new Stack<>();
        List<Integer> path = new ArrayList<>();

        stack.push(start);

        while (!stack.isEmpty()) {
            int node = stack.peek();

            if (adj.containsKey(node) && !adj.get(node).isEmpty()) {
                int next = adj.get(node).removeLast();
                stack.push(next);
            } else {
                path.add(stack.pop());
            }
        }


        Collections.reverse(path);


        int[][] result = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            result[i][0] = path.get(i);
            result[i][1] = path.get(i + 1);
        }

        return result;
    }
}
