package DSA.Graphs;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class TopologicalSort {
    //Topological Sort algorithm for acyclic directed graphs with weights. Topological Sort algorithm is a permutation of
    // vertices for a directed acyclic graph if for all directed edges 'u''v', u appears before v in the graph.
    // We then code and implement the job sequencing problem where:
    //
    //1. You are given a directed acyclic graph. The vertices represent tasks and edges represent dependencies between tasks.
    //2. You are required to find and print the order in which tasks could be done. The task that should be done at last
    // should be printed first and the task which should be done first should be printed last. This is called topological sort.
    public static void main(String[] args) {
        int nodes=7;
        int edges=8;
        List<String> detailList=new ArrayList<>();
        detailList.add("0 1 10");
        detailList.add("1 2 10");
        detailList.add("2 3 10");
        detailList.add("0 3 40");
        detailList.add("4 3 2");
        detailList.add("4 5 3");
        detailList.add("5 6 3");
        detailList.add("4 6 8");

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
        }

        for (List<Edge> e:
                graph) {
            System.out.println(e);
        }

        boolean[] visited=new boolean[nodes];
        Stack<Integer> stack=new Stack<>();
        for(int i=0;i<nodes;i++)
        {
            if(visited[i]==false)
            {
                topologicalStack(graph,i,visited,stack);
            }
        }

        while (stack.size()>0)
        {
            System.out.println(stack.pop());
        }

    }

    private static void topologicalStack(ArrayList<Edge>[] graph, int node, boolean[] visited, Stack<Integer> stack) {
        visited[node]=true;
        for (Edge edge:
             graph[node]) {
            if(visited[edge.neighbour]==false) {
                topologicalStack(graph,edge.neighbour,visited,stack);
            }
        }

        stack.push(node);
    }
}
