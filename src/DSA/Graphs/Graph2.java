package DSA.Graphs;

import java.util.*;

//2
public class Graph2 {

    static class Pair implements Comparable<Pair>{
        int weightSoFar;
        String pathSoFar;

        public Pair(int weightSoFar, String pathSoFar) {
            this.weightSoFar = weightSoFar;
            this.pathSoFar = pathSoFar;
        }

        @Override
        public String toString() {
            return "Pair{" +
                    "weightSoFar=" + weightSoFar +
                    ", pathSoFar='" + pathSoFar + '\'' +
                    '}';
        }

        @Override
        public int compareTo(Pair p) {
            return this.weightSoFar-p.weightSoFar;
        }
    }
    static Map<String,Integer> pathWeightMap=new HashMap<>();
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

        int src=0;
        int dest=6;

        boolean[] visited=new boolean[nodes];
        String path=String.valueOf(src);
        int pathWeight=0;
        smallestPath(graph, src, dest, visited, path, pathWeight);


        System.out.println("Map:"+pathWeightMap);
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        String minPath="";
        String maxPath="";

        int justGreaterThan40=Integer.MAX_VALUE;
        String justGreaterThan40Path="";

        int justSmallerThan40=Integer.MIN_VALUE;
        String justSmallerThan40Path="";

        PriorityQueue<Pair> pq=new PriorityQueue<>();

        for (Map.Entry<String,Integer> e :
                pathWeightMap.entrySet()) {
            int value = e.getValue();
            if(value <min) {
                min = value;
                minPath= (String) e.getKey();
            }
            if(value >max) {
                max = value;
                maxPath= (String) e.getKey();
            }

            if(value >40 && value <justGreaterThan40)
            {
                justGreaterThan40= value;
                justGreaterThan40Path=(String) e.getKey();
            }

            if(value <40 && value >justSmallerThan40)
            {
                justSmallerThan40= value;
                justSmallerThan40Path=(String) e.getKey();
            }

            if(pq.size()<3)
            {
                pq.add(new Pair(e.getValue(),e.getKey()));
            }
            else
            {
                if(e.getValue()>pq.peek().weightSoFar)
                {
                    pq.remove();
                    pq.add(new Pair(e.getValue(),e.getKey()));
                }
            }
        }
        System.out.println("Smallest path:"+minPath+" @"+min);
        System.out.println("Largest path:"+maxPath+" @"+max);

        System.out.println("Path just Greater than 40:"+justGreaterThan40Path+" @"+justGreaterThan40);
        System.out.println("Path just Smaller than 40:"+justSmallerThan40Path+" @"+justSmallerThan40);

        System.out.println("Priority queue:");
        for (Pair p :
                pq) {
            System.out.println(p);
        }
        System.out.println("The 3rd largest path:"+pq.peek().pathSoFar+" @"+pq.peek().weightSoFar);
        
        
        



    }

    private static void smallestPath(List<Edge>[] graph, int src, int dest, boolean[] visited, String path, int pathWeight) {
        if(src==dest)
        {
            pathWeightMap.put(path,pathWeight);
        }

        visited[src]=true;
        for (Edge edge :
                graph[src]) {
            if(visited[edge.neighbour]==false) {
                smallestPath(graph,edge.neighbour,dest,visited,path+edge.neighbour,pathWeight +edge.weight);
            }
        }
        visited[src]=false;
    }
}
