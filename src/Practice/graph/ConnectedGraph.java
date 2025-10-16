package Practice.graph;



import java.util.ArrayList;
import java.util.List;

public class ConnectedGraph {
    static List<ArrayList<Integer>> connectedComponents=new ArrayList<>();
    public static void main(String[] args) {
        int nodes=7;
        int edges=8;
        List<String> detailList=new ArrayList<>();
        detailList.add("0 1 10");
        detailList.add("2 3 10");
        detailList.add("4 5 10");
        detailList.add("5 6 40");
        detailList.add("4 6 2");

        detailList.add("0 2 2");
        detailList.add("1 3 2");
        detailList.add("2 4 2");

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

        for (int i=0;i<nodes;i++)
        {
            ArrayList<Integer> subConnectedComponents=new ArrayList<>();
            if(visited[i]==false) {
                connectedComponents(graph, i, visited, subConnectedComponents);
                connectedComponents.add(subConnectedComponents);
            }

        }

        System.out.println("List of connected components in graph:"+connectedComponents);

        if(connectedComponents.size()==1)
        {
            System.out.println("Graph is completely connected");
        }
        else
        {
            System.out.println("Graph is not completely connected");
        }
    }

    private static void connectedComponents(List<Edge>[] graph, int i, boolean[] visited, List<Integer> subConnectedComponents) {
        if(graph.length==0)
                return;

        subConnectedComponents.add(i);
        visited[i]=true;
        for (Edge e :
                graph[i]) {
            if(visited[e.neighbour]==false) {
                connectedComponents(graph, e.neighbour, visited, subConnectedComponents);
            }
        }

    }
}
