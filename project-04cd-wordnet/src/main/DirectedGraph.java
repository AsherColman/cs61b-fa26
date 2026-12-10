package main;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class DirectedGraph {
    private Map<Integer, Set<Integer>> adjacency;
    public DirectedGraph() {
        adjacency = new HashMap<>();
    }
    public void addNode(int id) {
        adjacency.putIfAbsent(id, new HashSet<>());
    }
    public void addEdge(int from, int to) {
        addNode(from);
        addNode(to);
        adjacency.get(from).add(to);
    }
    public Set<Integer> reachableFrom(Set<Integer> startIds) {
        Set<Integer> visited = new HashSet<>();

        for (int id : startIds) {
            dfs(id, visited);
        }
        return visited;
    }

    private void dfs(int id, Set<Integer> visited) {
        if (visited.contains(id)) {
            return;
        }
        visited.add(id);
        for (int neighbor : adjacency.getOrDefault(id, Set.of())) {
            dfs(neighbor, visited);
        }
    }
}
