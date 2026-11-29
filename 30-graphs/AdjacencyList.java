import java.util.ArrayList;
import java.util.Scanner;

public class AdjacencyList {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in); System.out.print("Vertices (0-100): "); int n = in.nextInt();
        if (n < 0 || n > 100) { System.out.println("Invalid vertex count."); return; }
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>(); for (int i=0;i<n;i++) graph.add(new ArrayList<>());
        System.out.print("Edges (0-10000): "); int m = in.nextInt();
        if (m < 0 || m > 10000 || (n==0 && m>0)) { System.out.println("Invalid edge count."); return; }
        System.out.println("Enter undirected edge pairs:");
        for (int i=0;i<m;i++) { int a=in.nextInt(),b=in.nextInt(); if(a<0||a>=n||b<0||b>=n){System.out.println("Invalid endpoint.");return;} graph.get(a).add(b);graph.get(b).add(a); }
        System.out.println("Adjacency list:"); for(int v=0;v<n;v++){System.out.print(v+":");for(int next:graph.get(v))System.out.print(" "+next);System.out.println();}
    }
}
