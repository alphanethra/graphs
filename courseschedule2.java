class courseschedule2 {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
          List<List<Integer>> adj = new ArrayList<>();
        for(int i =0;i<numCourses;i++)
        {
            adj.add(new ArrayList<>());
        }
        int[] indeg =new int[numCourses];
        for(int [] pair :prerequisites)
        {
            int course=pair[0];
            int preq=pair[1];
            adj.get(preq).add(course);
            indeg[course]++;

        }
        Queue<Integer> q=new LinkedList<>();
        for(int i =0;i<numCourses;i++)
        {
            if(indeg[i]==0)
            {
                q.add(i);
            }
        }
        int []res=new int[numCourses];
        int i=0;
        while(!q.isEmpty())
        {
            int node =q.poll();
           res[i++]= node;
           for(int it:adj.get(node))
           {
            indeg[it]--;
            if(indeg[it]==0)
            {
                q.add(it);
            }
           }

        }return (i == numCourses) ? res : new int[0];
    }
}
