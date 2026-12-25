import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

public class Main {

    public static void main(String[] args) {
        ArrayList<ArrayList<ArrayList<Integer>>> adj = new ArrayList<>();

        adj.add(
            new ArrayList<>(
                Arrays.asList(
                    new ArrayList<>(Arrays.asList(1, 4)),
                    new ArrayList<>(Arrays.asList(2, 8))
                )
            )
        );

        adj.add(
            new ArrayList<>(
                Arrays.asList(
                    new ArrayList<>(Arrays.asList(0, 4)),
                    new ArrayList<>(Arrays.asList(4, 6)),
                    new ArrayList<>(Arrays.asList(2, 3))
                )
            )
        );

        adj.add(
            new ArrayList<>(
                Arrays.asList(
                    new ArrayList<>(Arrays.asList(0, 8)),
                    new ArrayList<>(Arrays.asList(3, 2)),
                    new ArrayList<>(Arrays.asList(1, 3))
                )
            )
        );

        adj.add(
            new ArrayList<>(
                Arrays.asList(
                    new ArrayList<>(Arrays.asList(2, 2)),
                    new ArrayList<>(Arrays.asList(4, 10))
                )
            )
        );

        adj.add(
            new ArrayList<>(
                Arrays.asList(
                    new ArrayList<>(Arrays.asList(1, 6)),
                    new ArrayList<>(Arrays.asList(3, 10))
                )
            )
        );
        int src = 0;
        System.out.println(Dijkstra(adj, src));
    }

    static ArrayList<Integer> Dijkstra(
        ArrayList<ArrayList<ArrayList<Integer>>> adj,
        int src
    ) {
        ArrayList<Integer> dist = new ArrayList<>();
        int size = adj.size();
        PriorityQueue<int[]> queue = new PriorityQueue<>(size, (a, b) -> Integer.compare(a[1], b[1]));

        for (int i = 0; i < size; i++) {
            dist.add(Integer.MAX_VALUE);
        }

        dist.set(src, 0);
        queue.offer(new int[] { src, 0 }); // node, weitght

        while (!queue.isEmpty()) {
            int n = queue.peek()[0];
            int w = queue.peek()[1];
            queue.poll();

            if (w > dist.get(n)) continue;

            for (ArrayList<Integer> obj : adj.get(n)) {
                int node = obj.get(0);
                int weight = obj.get(1);

                if (dist.get(node) > w + weight) {
                    dist.set(node, w + weight);
                    queue.offer(new int[] { node, w + weight });
                }
            }
        }
        
        return dist;
    }
}
