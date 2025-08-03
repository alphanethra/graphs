class town
 {
    public int findJudge(int n, int[][] trust) {
        
        int [] indeg =new int [n+1];
        int [] outdeg= new int[n+1];
        for(int i =0;i<trust.length;i++)
        {
            int in =trust[i][1];
            int out =trust[i][0];
            indeg[in]++;
            outdeg[out]++;

        }
        for(int i =1;i<=n;i++)
        {
            if(indeg[i]==n-1 && outdeg[i]==0)  return i;
        }return -1;
    }
}