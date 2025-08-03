class safestate {
    public List<Integer> eventualSafeNodes(int[][] graph) {
    int V =graph.length;
    ArrayList<ArrayList<Integer>> adj =new ArrayList<>();
    for(int i =0;i<V;i++)
    {
        adj.add(new ArrayList<>());
    }
    for(int i =0;i<V;i++)
    {
        for(int j:graph[i])
        {
            adj.get(j).add(i);
        }
    }
    int [] indeg=new int[V];
    for(int i =0;i<V;i++)
    {
        for(int j:adj.get(i))
        {
            indeg[j]++;
        }
    }
    //kahn's BFS
    Queue<Integer> q =new LinkedList<>();
    for(int i=0;i<V;i++)
    {
        if(indeg[i]==0)
        {
            q.add(i);
        }
    }
    ArrayList<Integer>safe =new ArrayList<>();
    while(!q.isEmpty())
    {
        int node =q.poll();
        safe.add(node);
        for(int nei:adj.get(node))
        {
            indeg[nei]--;
            if(indeg[nei]==0)
            {
                q.add(nei);
                

            }
        }
    }Collections.sort(safe);
    return safe;
    }
}