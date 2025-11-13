package org.tsybus.util;

import org.tsybus.algorithm.Kruskal;
import org.tsybus.algorithm.Algorithm;
import org.tsybus.struct.Graph;
import org.tsybus.struct.Edge;
import org.tsybus.struct.MSTResult;

import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        Graph g = new Graph();

        if (args.length >= 1 && !(args[0].equals("-"))) {
            File f = new File(args[0]);
            if (!f.exists()) {
                System.err.println("Input file not found: " + args[0]);
                return;
            }
            try (BufferedReader br = new BufferedReader(new FileReader(f))) {
                String line;
                while ((line = br.readLine()) != null) {
                    line = line.trim();
                    if (line.isEmpty() || line.startsWith("#")) continue;
                    String[] parts = line.split("\\s+");
                    if (parts.length < 3) continue;
                    String u = parts[0];
                    String v = parts[1];
                    int w = Integer.parseInt(parts[2]);
                    g.addEdge(u, v, w);
                }
            }
        } else {
            int n = 8;
            int extraEdges = 6;
            Random rnd = new Random();

            for (int i = 0; i < n; ++i) g.addVertex(String.valueOf(i));

            for (int i = 1; i < n; ++i) {
                int to = rnd.nextInt(i);
                int w = 1 + rnd.nextInt(20);
                g.addEdge(String.valueOf(i), String.valueOf(to), w);
            }

            for (int i = 0; i < extraEdges; ++i) {
                int a = rnd.nextInt(n);
                int b = rnd.nextInt(n);
                if (a == b) { i--; continue; }
                int w = 1 + rnd.nextInt(30);
                g.addEdge(String.valueOf(a), String.valueOf(b), w);
            }

            System.out.println("Generated random graph with "
                    + g.getVertices().size() + " vertices and "
                    + uniqueEdgeCount(g) + " unique edges.");
        }

        System.out.println("\nOriginal Graph Edges");
        printUniqueEdges(g);

        Algorithm alg = new Kruskal();
        MSTResult res = alg.computeMST(g);
        List<Edge> mstEdges = new ArrayList<>(res.getEdges());

        System.out.println("\nMST (using " + alg.name() + ")");
        for (int i = 0; i < mstEdges.size(); ++i) {
            System.out.printf("[%d] %s%n", i, mstEdges.get(i).toString());
        }
        System.out.println("Total cost: " + res.getTotalCost());

        if (mstEdges.isEmpty()) {
            System.out.println("MST is empty, nothing to remove.");
            return;
        }

        Random rndRem = new Random();
        int removeIndex = rndRem.nextInt(mstEdges.size());
        Edge removed = mstEdges.remove(removeIndex);
        System.out.println("\nRemoved MST edge (index " + removeIndex + "): " + removed);

        Map<String, List<String>> adj = new HashMap<>();
        for (Edge e : mstEdges) {
            adj.computeIfAbsent(e.getFrom(), k -> new ArrayList<>()).add(e.getTo());
            adj.computeIfAbsent(e.getTo(), k -> new ArrayList<>()).add(e.getFrom());
        }

        Map<String, Integer> comp = new HashMap<>();
        int cid = 0;
        for (String v : g.getVertices()) {
            if (comp.containsKey(v)) continue;
            Stack<String> st = new Stack<>();
            st.push(v);
            comp.put(v, cid);
            while (!st.isEmpty()) {
                String cur = st.pop();
                for (String to : adj.getOrDefault(cur, Collections.emptyList())) {
                    if (!comp.containsKey(to)) {
                        comp.put(to, cid);
                        st.push(to);
                    }
                }
            }
            cid++;
        }

        System.out.println("\nComponents after removal (vertex:component):");
        for (String v : g.getVertices()) {
            System.out.printf("%s:%d ", v, comp.getOrDefault(v, -1));
        }
        System.out.println();

        Edge best = null;
        for (Edge e : g.getAllEdges()) {
            if (isSameUndirectedEdge(e, removed)) continue;

            int ca = comp.getOrDefault(e.getFrom(), -1);
            int cb = comp.getOrDefault(e.getTo(), -1);
            if (ca != -1 && cb != -1 && ca != cb) {
                if (best == null || e.getWeight() < best.getWeight()) best = e;
            }
        }

        if (best == null) {
            System.out.println("No replacement edge found - graph becomes disconnected.");
        } else {
            System.out.println("\nReplacement edge chosen: " + best);
            mstEdges.add(best);
            long newCost = 0;
            for (Edge e : mstEdges) newCost += e.getWeight();

            System.out.println("\nNew MST edges");
            for (int i = 0; i < mstEdges.size(); ++i) {
                System.out.printf("[%d] %s%n", i, mstEdges.get(i).toString());
            }
            System.out.println("New total cost: " + newCost);
        }
    }

    private static boolean isSameUndirectedEdge(Edge a, Edge b) {
        if (a == null || b == null) return false;
        boolean direct = a.getFrom().equals(b.getFrom()) && a.getTo().equals(b.getTo()) && a.getWeight() == b.getWeight();
        boolean reversed = a.getFrom().equals(b.getTo()) && a.getTo().equals(b.getFrom()) && a.getWeight() == b.getWeight();
        return direct || reversed;
    }

    private static void printUniqueEdges(Graph g) {
        Set<String> seen = new HashSet<>();
        for (Edge e : g.getAllEdges()) {
            String a = e.getFrom(), b = e.getTo();
            String key = (a.compareTo(b) <= 0) ? (a + "#" + b + "#" + e.getWeight())
                    : (b + "#" + a + "#" + e.getWeight());
            if (!seen.contains(key)) {
                System.out.println(e);
                seen.add(key);
            }
        }
    }

    private static int uniqueEdgeCount(Graph g) {
        Set<String> seen = new HashSet<>();
        for (Edge e : g.getAllEdges()) {
            String a = e.getFrom(), b = e.getTo();
            String key = (a.compareTo(b) <= 0) ? (a + "#" + b + "#" + e.getWeight())
                    : (b + "#" + a + "#" + e.getWeight());
            seen.add(key);
        }
        return seen.size();
    }
}
