package DSA.Graphs;

//4
public class NumberOfIslands {
    public static void main(String[] args) {
        //Here in graph 2D array group of 0s means an island and 1 is water so in below there are 3 islands
        //This question will be solved similar to the one which we solved earlier in connected graph question
        int[][] graph={
                {0,0,1,1,1,1,1,1},
                {0,0,1,1,1,1,1,1},
                {1,1,1,1,1,1,1,0},
                {1,1,0,0,0,1,1,0},
                {1,1,1,1,0,1,1,0},
                {1,1,1,1,0,1,1,0},
                {1,1,1,1,1,1,1,0},
                {1,1,1,1,1,1,1,0}
        };

        boolean[][] visited=new boolean[graph.length][graph[0].length];
        int count=0;
        for (int i=0;i<graph.length;i++)
        {
            for (int j=0;j<graph[i].length;j++)
            {
                if(graph[i][j]==0 && visited[i][j]==false)
                {
                    countTheIslands(graph,i,j,visited);
                    count++;
                }
            }
        }

        System.out.println("Number of islands:"+count);

    }

    private static void countTheIslands(int[][] graph, int i, int j, boolean[][] visited) {
        if(i<0||j<0||i>=graph.length||j>=graph[i].length||graph[i][j]==1||visited[i][j]==true)
            return;

        visited[i][j]=true;
        countTheIslands(graph,i-1,j,visited);
        countTheIslands(graph,i,j+1,visited);
        countTheIslands(graph,i+1,j,visited);
        countTheIslands(graph,i,j-1,visited);
    }
}
