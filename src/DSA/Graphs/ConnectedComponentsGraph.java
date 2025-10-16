package DSA.Graphs;

import java.util.ArrayList;
import java.util.List;
//3
public class ConnectedComponentsGraph {
    static List<List<Integer>> finalConnectedComponents=new ArrayList<>();
    public static void main(String[] args) {
        int nodes=7;
        int edges=5;
        List<String> detailList=new ArrayList<>();
        detailList.add("0 1 10");
        detailList.add("2 3 10");
        detailList.add("4 5 10");
        detailList.add("5 6 40");
        detailList.add("4 6 2");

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

        boolean[] visited=new boolean[nodes];
        for (int i=0;i<nodes;i++) {
            List<Integer> connectedPath=new ArrayList<>();
            if(visited[i]==false) {
                connectedComponents(graph, i, visited, connectedPath);
                finalConnectedComponents.add(connectedPath);
            }

        }
        System.out.println(finalConnectedComponents);


        //Most imp problem: Find if the graph is connected means from each node path to other node a path is there
        //So, the solution will be this code only we'll only check if our finalConnectedComponents list has only one element
        // so, it'll specify that the graph is completely connected

        if(finalConnectedComponents.size()==1)
        {
            System.out.println("This graph is connected");
        }
        else {
            System.out.println("This graph is not connected");
        }
    }

    private static void connectedComponents(List<Edge>[] graph,int src,boolean[] visited,List<Integer> connectedPath) {
        visited[src]=true;
        connectedPath.add(src);
        for (Edge edge:
                graph[src]) {
            if(visited[edge.neighbour]==false)
            {
                connectedComponents(graph,edge.neighbour,visited,connectedPath);
            }
        }

    }
}
