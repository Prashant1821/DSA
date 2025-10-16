package Practice.graph;



import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class HamiltonianCycle {
    public static void main(String[] args) {
        int nodes=7;
        int edges=8;
        List<String> detailList=new ArrayList<>();
        detailList.add("0 1 10");
        detailList.add("1 2 10");
        detailList.add("2 3 10");
        detailList.add("0 3 10");
        detailList.add("3 4 10");
        detailList.add("4 5 10");
        detailList.add("5 6 10");
        detailList.add("4 6 10");
        detailList.add("2 5 10");

        ArrayList<Edge>[] graph=new ArrayList[nodes];

        for (int i=0;i<nodes;i++)
        {
            graph[i]=new ArrayList<>();
        }

        for (int i=0;i<detailList.size();i++)
        {
            String[] s = detailList.get(i).split(" ");
            int n1=Integer.valueOf(s[0]);
            int n2=Integer.valueOf(s[1]);
            int wt=Integer.valueOf(s[2]);

            graph[n1].add(new Edge(n1,n2,wt));
            graph[n2].add(new Edge(n2,n1,wt));
        }

        for (List<Edge> e:
                graph) {
            System.out.println(e);
        }

        int source=0;
        String pathCovered= String.valueOf(source);
        //boolean[] visited=new boolean[nodes];//since its size will always be fixed but we need dynamic resizing

        Set<Integer> visited=new HashSet<>();

        hamiltonianCycle(graph,source,pathCovered,visited,source);
    }

    private static void hamiltonianCycle(ArrayList<Edge>[] graph, int source, String pathCovered, Set<Integer> visited, int origin) {

        if(visited.size()==graph.length-1)
        {
            System.out.print("Path covered:"+pathCovered);
            boolean isHamiltonian=false;
            for (Edge e :
                    graph[source]) {
                if(e.neighbour==origin)
                {
                    isHamiltonian=true;
                }
            }

            if(isHamiltonian)
                System.out.println("-->Hamiltonian cycle");
            else
                System.out.println();
        }


        visited.add(source);
        for (Edge e :
                graph[source]) {
            if (!visited.contains(e.neighbour))
            {
                hamiltonianCycle(graph,e.neighbour,pathCovered+e.neighbour,visited,origin);
            }
        }
        visited.remove(source);
    }
}
