package DSA.Graphs;


import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Pair4{
    int vertex;
    int time;

    public Pair4(int vertex, int time) {
        this.vertex = vertex;
        this.time = time;
    }
}
public class SpreadInfection {
    //If a person is infected in t=1, how many people he'll spread infection in t=n time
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

        int infectedNode=6;
        int[] visited=new int[nodes];
        Arrays.fill(visited,-1);
        ArrayDeque<Pair4> queue=new ArrayDeque<>();
        queue.add(new Pair4(infectedNode,1));//t=1 only node->6 is infected

        int infectedCount=0;
        while (queue.size()>0)
        {
            Pair4 infected = queue.removeFirst();
            if(visited[infected.vertex]!=-1)
            {
                continue;
            }
            if(infected.time>3)
            {
                break;
            }
            infectedCount++;
            visited[infected.vertex]=infected.time;
            for (Edge edge :
                    graph[infected.vertex]) {
                if(visited[edge.neighbour]==-1)
                {
                    queue.add(new Pair4(edge.neighbour, infected.time+1));
                }
            }
        }

        System.out.println("No of infected people:"+infectedCount);
    }
}
