class Pair{
    int first,sec;
    Pair(int first,int sec)
    {
        this.first =first;
        this.sec=sec;
    }
}
    // User function Template for Java

class shortestpathDAG {
    private static void toposort(int node,boolean[]vis, ArrayList<ArrayList<Pair>> adj,Stack<Integer>st)
    {
        vis[node]=true;
        for(Pair it:adj.get(node))
        {
            int v = it.first;
            if(!vis[v])
            {
                toposort(v,vis,adj,st);
            }
        }st.push(node);
    }
    public int[] shortestPath(int V, int E, int[][] edges) {
        // Code here
        ArrayList<ArrayList<Pair>> adj =new ArrayList<>();
        for(int i =0;i< V;i++)
        {
            adj.add(new ArrayList<>());
        }
        boolean[] vis =new boolean [V];
        for(int[] edge :edges)
        {
            int u =edge[0],v=edge[1],wt=edge[2];
            adj.get(u).add(new Pair(v,wt));
            
        }
        int[]dis=new int[V];
        Stack<Integer>st =new Stack<>();
        for(int i =0;i<V;i++)
        {
            if(vis[i]==false)
            {
                toposort(i,vis,adj,st);
            }
        }
        Arrays.fill(dis,Integer.MAX_VALUE);
        dis[0]=0;
        while(!st.isEmpty())
        {
            int node =st.pop();
            if(dis[node] != Integer.MAX_VALUE)
            {
                for(Pair it :adj.get(node))
                {
                    int v = it.first;
                    int wt =it.sec;
                    if(dis[node]+wt <dis[v])
                    {
                        dis[v]= dis[node]+wt;
                        
                    }
                }
            }
        }
        for(int i =0;i<V;i++)
        {
            if(dis[i]==Integer.MAX_VALUE)  dis[i]=-1;
        }return dis;
    }
}