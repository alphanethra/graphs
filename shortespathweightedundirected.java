class Pair{
    int vertex ,weight;
    Pair(int vertex,int weight)
    {
        this.vertex =vertex;
        this.weight =weight;
    }
}
class shortestpathweightedundirected {
    public List<Integer> shortestPath(int n, int m, int edges[][]) {
        List<List<Pair>> adj =new ArrayList<>();
        for(int i =0;i<=n;i++)
        {
            adj.add(new ArrayList<>());
        }
        for(int [] edge :edges)
        {
            int u =edge[0],v=edge[1],wt=edge[2];
            adj.get(u).add( new Pair (v,wt));
            adj.get(v).add(new Pair(u,wt));
        }
        int []dist =new int[n+1];
        int []parent =new int[n+1];
       PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> a.weight - b.weight);

        for(int i =1;i<=n;i++)
        {
            dist[i]=Integer.MAX_VALUE;
            parent[i]=i;
        }
        dist[1]=0;
        pq.offer(new Pair(1,0));
        while(!pq.isEmpty())
        {
            Pair current = pq.poll();
            int u = current.vertex;
            int d= current.weight;
            for(Pair nei :adj.get(u))
            {
                int v =nei.vertex;
                int wt =nei.weight;
                if(d + wt < dist[v])
                {
                    dist[v]=d+wt;
                    parent[v]=u;
                    pq.add(new Pair(v,dist[v]));
                }
            }
        }
        List<Integer> ans =new ArrayList<>();
        if(dist[n]==Integer.MAX_VALUE)
        {
              ans.add(-1);
            return ans;
            
        }else
        {
             int curr =n;
        while(parent[curr]!=curr)
        {
            ans.add(curr);
            curr = parent[curr];
            
        }ans.add(1);
        ans.add(dist[n]);
        Collections.reverse(ans);
        return ans;
            
        }
      
       
    }
}