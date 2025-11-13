package org.tsybus.struct;

import java.util.*;

public class Graph {
    private Map<String, List<Edge>> adjList = new HashMap<>();

    public void addVertex(String v){
        adjList.putIfAbsent(v, new ArrayList<>());
    }

    public void ensureVertex(String v) {
        addVertex(v);
    }

    public void addEdge(String from, String to, int weight){
        addVertex(from);
        addVertex(to);
        adjList.get(from).add(new Edge(from, to, weight));
        adjList.get(to).add(new Edge(to, from, weight));
    }

    public List<Edge> getEdges(String v){
        return adjList.getOrDefault(v, new ArrayList<>());
    }

    public Set<String> getVertices(){
        return new LinkedHashSet<>(adjList.keySet());
    }

    public List<String> getNeighbors(String v) {
        List<String> neighbors = new ArrayList<>();
        for (Edge e : adjList.getOrDefault(v, new ArrayList<>())) {
            neighbors.add(e.getTo());
        }
        return neighbors;
    }

    public List<Edge> getAllEdges() {
        List<Edge> edges = new ArrayList<>();
        Set<String> seen = new HashSet<>();
        for (Map.Entry<String, List<Edge>> entry : adjList.entrySet()) {
            for (Edge e : entry.getValue()) {
                String a = e.getFrom();
                String b = e.getTo();
                String key;
                if (a.compareTo(b) <= 0) key = a + "#" + b + "#" + e.getWeight();
                else key = b + "#" + a + "#" + e.getWeight();
                if (seen.add(key)) {
                    edges.add(e);
                }
            }
        }
        return edges;
    }
}
