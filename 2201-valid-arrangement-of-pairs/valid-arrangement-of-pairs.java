class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> deg = new HashMap<>(); // out - in

        for (int[] p : pairs) {
            adj.computeIfAbsent(p[0], k -> new ArrayDeque<>()).add(p[1]);
            deg.merge(p[0], 1, Integer::sum);
            deg.merge(p[1], -1, Integer::sum);
        }

        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> e : deg.entrySet()) {
            if (e.getValue() == 1) { start = e.getKey(); break; }
        }

        Deque<Integer> stack = new ArrayDeque<>();
        List<Integer> path = new ArrayList<>();
        stack.push(start);

        while (!stack.isEmpty()) {
            int u = stack.peek();
            Deque<Integer> nb = adj.get(u);
            if (nb != null && !nb.isEmpty()) {
                stack.push(nb.poll());
            } else {
                path.add(stack.pop());
            }
        }

        Collections.reverse(path);

        int[][] res = new int[pairs.length][];
        for (int i = 0; i < pairs.length; i++) {
            res[i] = new int[]{path.get(i), path.get(i + 1)};
        }
        return res;
    }
}