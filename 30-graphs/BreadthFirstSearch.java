import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;
import java.util.Scanner;

public class BreadthFirstSearch {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);System.out.print("Vertices (1-100): ");int n=in.nextInt();
        if(n<1||n>100){System.out.println("Vertex count must be between 1 and 100.");return;}
        ArrayList<ArrayList<Integer>> g=new ArrayList<>();for(int i=0;i<n;i++)g.add(new ArrayList<>());
        System.out.print("Edges (0-10000): ");int m=in.nextInt();if(m<0||m>10000){System.out.println("Invalid edge count.");return;}
        System.out.println("Enter undirected edge pairs:");for(int i=0;i<m;i++){int a=in.nextInt(),b=in.nextInt();if(a<0||a>=n||b<0||b>=n){System.out.println("Invalid endpoint.");return;}g.get(a).add(b);g.get(b).add(a);}
        System.out.print("Start vertex: ");int start=in.nextInt();if(start<0||start>=n){System.out.println("Invalid start vertex.");return;}
        boolean[] seen=new boolean[n];Queue<Integer> q=new ArrayDeque<>();q.add(start);seen[start]=true;System.out.print("BFS order: ");
        while(!q.isEmpty()){int v=q.remove();System.out.print(v+" ");for(int next:g.get(v))if(!seen[next]){seen[next]=true;q.add(next);}}
        System.out.println();
    }
}
