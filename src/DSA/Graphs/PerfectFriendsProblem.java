package DSA.Graphs;

import java.util.ArrayList;
import java.util.List;

class Edge2
{
    int source;
    int neighbour;

    public Edge2(int source, int neighbour) {
        this.source = source;
        this.neighbour = neighbour;
    }

    @Override
    public String toString() {
        return "Edge{" +
                "source=" + source +
                ", neighbour=" + neighbour +
                '}';
    }
}
//5
public class PerfectFriendsProblem {
    /*      1. You are given a number n (representing the number of students). Each student will have an id from 0 to n - 1.
            2. You are given a number k (representing the direct friendships)
            3. In the next k lines, two numbers are given separated by a space. The numbers are ids of students and direct friendship

        Firstly we have to find clubs where students are directly connected to each other
        You have to find in how many ways can we select a pair of students such that both students are from different clubs.*/

    static List<List<Integer>> finalConnectedComponents=new ArrayList<>();
    public static void main(String[] args) {
         int n=7;  //students
        int k=5; //direct friendships

        List<String> detailList=new ArrayList<>();
        detailList.add("0 1");
        detailList.add("2 3");
        detailList.add("4 5");
        detailList.add("5 6");
        detailList.add("4 6");

        List<Edge2>[] graph=new ArrayList[n];

        for (int i=0;i<n;i++)
        {
            graph[i]=new ArrayList<>();
        }

        for (int i=0;i<k;i++)
        {
            String[] parts=detailList.get(i).split(" ");
            int n1=Integer.parseInt(parts[0]);
            int n2=Integer.parseInt(parts[1]);

            graph[n1].add(new Edge2(n1,n2));
            graph[n2].add(new Edge2(n2,n1));
        }

        for (List<Edge2> e:
                graph) {
            System.out.println(e);
        }

        boolean[] visited=new boolean[n];
        for (int i=0;i<n;i++) {
            List<Integer> connectedPath=new ArrayList<>();
            if(visited[i]==false) {
                clubs(graph, i, visited, connectedPath);
                finalConnectedComponents.add(connectedPath);
            }

        }

        System.out.println("Clubs:"+finalConnectedComponents);

        int pairs=0;
        for (int i=0;i<finalConnectedComponents.size();i++)
        {
            for (int j=i+1;j<finalConnectedComponents.size();j++)
            {
                pairs+=finalConnectedComponents.get(i).size()*finalConnectedComponents.get(j).size();
            }
        }
        System.out.println("Total pairs from the clubs:"+pairs);

    }

    private static void clubs(List<Edge2>[] graph, int i, boolean[] visited, List<Integer> connectedPath) {
        visited[i]=true;
        connectedPath.add(i);
        for (Edge2 edge:
                graph[i]) {
            if(visited[edge.neighbour]==false)
            {
                clubs(graph,edge.neighbour,visited,connectedPath);
            }
        }
    }

}
