import java.util.ArrayList;
import java.util.PriorityQueue;
import java.util.Arrays;


//intuition : signal is sent to all nodes at same time, and it is sent through shortest edge to respective nodes
//total time is max of dist array so we can use dijkstra to calculate dist array and return max of dist array

public class NetworkTimeDelay {
    static class Edge{
        int src;
        int dest;
        int wt;
        public Edge(int s, int d, int wt){
            this.src = s;
            this.dest = d;
            this.wt = wt;
        }
    }
    static class Pair implements Comparable<Pair>{
        int n;
        int d;
        public Pair(int n, int d){
            this.n = n;
            this.d = d;
        }
        public int compareTo(Pair p2){
            return this.d - p2.d;
        }
    }
    public int networkDelayTime(int[][] times, int n, int k) {
        ArrayList<Edge> g[] = new ArrayList[n+1];
        for(int i=1;i<g.length;i++){
            g[i] = new ArrayList<>();
        }
        for(int t[] : times){
            g[t[0]].add(new Edge(t[0], t[1], t[2])); 
        }
        int dist[] = new int[n+1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;
        boolean vis[] = new boolean[n+1];  
        PriorityQueue<Pair> pq = new PriorityQueue<>();

        pq.add(new Pair(k, 0));
        while(!pq.isEmpty()){
            Pair curr = pq.remove();
            if(!vis[curr.n]){
                vis[curr.n] = true;
                for(int i=0;i<g[curr.n].size();i++){
                    Edge e = g[curr.n].get(i);
                    int u = e.src;
                    int v = e.dest;
                    int wt = e.wt;
                    if(dist[u] + wt < dist[v]){
                        dist[v] = dist[u] + wt;
                        pq.add(new Pair(v, dist[v]));
                    }
                }
            }
        }

        int ans = 0;
        for(int i=1;i<dist.length;i++){
            if(dist[i] == Integer.MAX_VALUE) return -1;
            ans = Math.max(ans, dist[i]);
        }
        return ans;
    }
}
