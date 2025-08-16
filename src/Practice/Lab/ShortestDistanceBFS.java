package Practice.Lab;

import java.util.*;

public class ShortestDistanceBFS {
    public static List<Integer> bfs(int n, int m, int[][] edges, int s) {
        if (n < 1 || edges == null || s < 1) {
            return null;
        }

        // Step 1
        List<Set<Integer>> tree = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            tree.add(new HashSet<>());
        }
        for (int[] edge : edges) {
            int a = edge[0];
            int b = edge[1];
            tree.get(a - 1).add(b);
            tree.get(b - 1).add(a);
        }

        // Step 2
        List<Integer> res = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            if (i == s) {
                continue;
            }

            Set<Integer> root = tree.get(i - 1);
            if (root.isEmpty()) {
                res.add(-1);
                continue;
            }

            Queue<Integer> queue = new LinkedList<>(root);
            int height = 1;
            boolean[] visited = new boolean[n];
            boolean found = false;

            while (!queue.isEmpty()) {
                Queue<Integer> queueNew = new LinkedList<>();
                while (!queue.isEmpty()) {
                    int v = queue.poll();
                    if (!visited[v - 1]) {
                        visited[v - 1] = true;
                        if (v == s) {
                            res.add(height * 6);
                            found = true;
                            break;
                        }
                        if (!tree.get(v - 1).isEmpty()) {
                            queueNew.addAll(tree.get(v - 1));
                        }
                    }
                }
                if (found) {
                    break;
                }
                queue = queueNew;
                height++;
            }
        }

        return res;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int q = Integer.parseInt(scanner.nextLine().trim());

        for (int i = 0; i < q; i++) {
            String[] input = scanner.nextLine().trim().split(" ");
            int n = Integer.parseInt(input[0]);
            int m = Integer.parseInt(input[1]);

            int[][] edges = new int[m][2];
            for (int j = 0; j < m; j++) {
                String[] edgeInput = scanner.nextLine().trim().split(" ");
                edges[j][0] = Integer.parseInt(edgeInput[0]);
                edges[j][1] = Integer.parseInt(edgeInput[1]);
            }

            int s = Integer.parseInt(scanner.nextLine().trim());

            List<Integer> result = bfs(n, m, edges, s);
            System.out.println(String.join(" ", result.stream().map(Object::toString).toArray(String[]::new)));
        }

        scanner.close();
    }
}
