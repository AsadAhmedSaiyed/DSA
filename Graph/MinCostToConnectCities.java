import java.util.Arrays;
import java.util.ArrayList;
import java.util.PriorityQueue;

public class MinCostToConnectCities {
    static class Edge implements Comparable<Edge>{
        int dest;
        int cost;
        public Edge(int dest, int cost){
            this.dest = dest;
            this.cost = cost;
        }
        @Override
        public int compareTo(Edge e2){
            return this.cost - e2.cost;
        }
    }
    public static int connectCities(int cities[][]){
        PriorityQueue<Edge> pq = new PriorityQueue<>();
        boolean vis[] = new boolean[cities.length];
        pq.add(new Edge(0,0));
        int finalCost = 0;
        while(!pq.isEmpty()){
            Edge curr = pq.remove();
            if(vis[curr.dest]) continue;
            vis[curr.dest] = true;
            finalCost += curr.cost;
            for(int i=0;i<cities[curr.dest].length;i++){
                if(cities[curr.dest][i] != 0){
                    pq.add(new Edge(i, cities[curr.dest][i]));
                }
            }
        }
        return finalCost; 
    }
    private int find(int x, int par[]){
        if(par[x] == x){
            return x;
        }
        return par[x] = find(par[x], par);
    }
    private void union(int a, int b, int rank[], int par[]){
        int parA = find(a, par);
        int parB = find(b, par);

        if(rank[parA] == rank[parB]){
            par[parB] = parA;
            rank[parA]++;
        }
        else if(rank[parA] < rank[parB]){
            par[parA] = parB;
        }else{
            par[parB] = parA;
        }
    }
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        ArrayList<int []> edges = new ArrayList<>();
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                int xi = points[i][0];
                int yi = points[i][1];
                int xj = points[j][0];
                int yj = points[j][1];

                int dist = Math.abs(xi-xj) + Math.abs(yi-yj);

                edges.add(new int[]{i, j, dist});
            }
        }

        edges.sort((a, b)->Integer.compare(a[2], b[2]));

        int rank[] = new int[n];
        int par[] = new int[n];
        int ans = 0;
        for(int i=0;i<n;i++){
            par[i] = i;
        }

        for(int e[] : edges){
            int dist = e[2];
            int u = e[0];
            int v = e[1];
            
            int parU = find(u, par);
            int parV = find(v, par);

            if(parU != parV){
                union(u, v, rank, par);
                ans += dist;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int cities[][] = {
            {0,1,2,3,4},
            {1,0,5,0,7},
            {2,5,0,6,0},
            {3,0,6,0,0},
            {4,7,0,0,0}
        };
        System.out.println(connectCities(cities));
    }

    //inuition use prim by array to store distance of each node from the mst and use visited array to mark nodes which are already in mst
    //then update the distance of each node from the mst by checking the distance of each node from the newly added node in mst and if it is less than the current distance then update it 
    // and then find the next node with minimum distance from the mst and add it to the mst and repeat this process until all nodes are added to the mst
    public int minCostConnectPoints2(int[][] points) {
        int n = points.length;
        int ans = 0;
        int dist[] = new int[n];
        boolean vis[] = new boolean[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        int edges  = 0;
        int node = 0;
        while(edges < n-1){
            vis[node] = true;
            int nextNode = -1;
            for(int i=0;i<n;i++){
                if(vis[i]) continue;
                int curDist = Math.abs(points[i][0]-points[node][0]) + Math.abs(points[i][1]-points[node][1]);
                dist[i] = Math.min(dist[i], curDist);
                if(nextNode == -1 || dist[i] < dist[nextNode]){
                    nextNode = i;
                }
            }
            ans += dist[nextNode];
            node = nextNode;
            edges++;
        }
        return ans;
    }
}
