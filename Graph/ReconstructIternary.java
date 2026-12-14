import java.util.*;

//intuition store nodes of graphs as string in hashmap and use priority to store list of neightbours becuase PQ store string in lexical order
//use dfs for traversal and add nodes to linkedlist in reverse order by add first after dfs is completed 
//dry to know reasoning behind adding first after dfs is completed because we want to add the nodes in reverse order of traversal so that when we return the linkedlist it will be in the correct order of itinerary    

public class ReconstructIternary {

    public String findItinerary(List<List<String>> tickets) {
        HashMap<String, PriorityQueue<String>> map = new HashMap<>();
        for (List<String> ticket : tickets) {
            map.putIfAbsent(ticket.get(0), new PriorityQueue<>());
            map.get(ticket.get(0)).add(ticket.get(1));
        }
        LinkedList<String> res = new LinkedList<>();
        dfs("JFK", map, res);
        return String.join(",", res);
    }

    private void dfs(String airport, HashMap<String, PriorityQueue<String>> map, LinkedList<String> res) {
        while (map.containsKey(airport) && !map.get(airport).isEmpty()) {
            String nextAirport = map.get(airport).poll();
            dfs(nextAirport, map, res);
        }
        res.addFirst(airport);
    }
}