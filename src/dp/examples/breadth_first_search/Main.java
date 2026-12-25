import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class Main {

    public static void main(String[] args) throws NumberFormatException {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        adj.add(new ArrayList<>(Arrays.asList(1, 2)));
        adj.add(new ArrayList<>(Arrays.asList(0, 2)));
        adj.add(new ArrayList<>(Arrays.asList(0, 1, 3, 4))); 
        adj.add(new ArrayList<>(Arrays.asList(2)));  
        adj.add(new ArrayList<>(Arrays.asList(2))); 
        
        System.out.print(Bfs(adj, 0));

    }


    static ArrayList<Integer> Bfs(ArrayList<ArrayList<Integer>> adj, int src) {
        int v = adj.size();
        boolean visited[] = new boolean[v];
        ArrayList<Integer> res = new ArrayList<>();
        Queue<Integer> queue = new LinkedList<>();
        visited[src] = true;
        queue.add(src);

        while (!queue.isEmpty()) {
            int current = queue.poll();
            res.add(current);

            for (int i : adj.get(current)) {
                if (!visited[i]) {
                    visited[i] = true;
                    queue.add(i);
                }
            }
        }
        
        return res;
    }
}