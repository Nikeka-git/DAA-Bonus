package org.tsybus.struct;

import java.util.Objects;

public class Edge {
    private String from;
    private String to;
    private int weight;

    public Edge(String from, String to, int weight){
        this.from = from;
        this.to = to;
        this.weight = weight;
    }

    public String getFrom(){
        return from;
    }
    public String getTo(){
        return to;
    }

    public int getWeight(){
        return weight;
    }

    @Override
    public String toString(){
        return from + "->" + to + "(" +  weight + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Edge)) return false;
        Edge e = (Edge) o;
        boolean direct = Objects.equals(this.from, e.from) && Objects.equals(this.to, e.to);
        boolean reversed = Objects.equals(this.from, e.to) && Objects.equals(this.to, e.from);
        return (direct || reversed) && this.weight == e.weight;
    }

    @Override
    public int hashCode() {
        String a = from == null ? "" : from;
        String b = to == null ? "" : to;
        if (a.compareTo(b) > 0) { String t = a; a = b; b = t; }
        return Objects.hash(a, b, weight);
    }
}
