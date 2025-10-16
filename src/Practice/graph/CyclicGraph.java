package Practice.graph;



import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

class Pair2{
    int vertex;
    String pathSoFar;

    public Pair2(int vertex, String pathSoFar) {
        this.vertex = vertex;
        this.pathSoFar = pathSoFar;
    }
}
public class CyclicGraph {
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

        boolean[] visited=new boolean[nodes];
        Deque<Pair> queue=new ArrayDeque<>();

        boolean isCycle=false;
        for (int i=0;i<nodes;i++)
        {
            queue.add(new Pair(i,i+""));
            while (queue.size()>0)
            {
                Pair removedNode = queue.removeFirst();
                if(visited[removedNode.vertex]==true)
                {
                    isCycle=true;
                    break;
                }
                visited[removedNode.vertex]=true;
                for (Edge e :
                        graph[removedNode.vertex]) {
                    if (visited[e.neighbour] == false)
                    {
                        queue.add(new Pair(e.neighbour,removedNode.pathSoFar+e.neighbour));
                    }
                }
            }
            if(isCycle)
            {
                System.out.println("Graph has cycle");
                break;
            }
        }

    }
}
