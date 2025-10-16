package DSA.Graphs;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class IterativeDFS {
    static class Pair{
        int vertex;
        String psf;

        public Pair(int vertex, String psf) {
            this.vertex = vertex;
            this.psf = psf;
        }
    }
    public static void main(String[] args) {
        int nodes=7;
        int edges=8;
        List<String> detailList=new ArrayList<>();
        detailList.add("0 1 10");
        detailList.add("1 2 10");
        detailList.add("2 3 10");
        detailList.add("0 3 40");
        detailList.add("3 4 2");
        detailList.add("4 5 3");
        detailList.add("5 6 3");
        detailList.add("4 6 8");

        List<Edge>[] graph=new ArrayList[nodes];
        for (int i=0;i<nodes;i++)
        {
            graph[i]=new ArrayList<>();
        }

        for (int i=0;i<edges;i++)
        {
            String[] parts=detailList.get(i).split(" ");
            int n1=Integer.parseInt(parts[0]);
            int n2=Integer.parseInt(parts[1]);
            int wt=Integer.parseInt(parts[2]);

            graph[n1].add(new Edge(n1,n2,wt));
            graph[n2].add(new Edge(n2,n1,wt));
        }

        for (List<Edge> e:
                graph) {
            System.out.println(e);
        }

        Stack<Pair> stack=new Stack<>();
        int src=0;
        stack.push(new Pair(src,src+""));
        boolean[] visited=new boolean[nodes];
        while (stack.size()>0)
        {
            Pair poppedNode = stack.pop();
            if(visited[poppedNode.vertex]==true)
            {
                continue;
            }
            System.out.println(poppedNode.vertex+" @"+poppedNode.psf);
            visited[poppedNode.vertex]=true;
            for (Edge e :
                    graph[poppedNode.vertex]) {
                if (visited[e.neighbour] == false)
                {
                    stack.push(new Pair(e.neighbour,poppedNode.psf+e.neighbour));
                }
            }
        }


    }


}
