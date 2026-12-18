class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        int[] dis=new int[n+1];
        Arrays.fill(dis,Integer.MAX_VALUE);
        dis[k]=0;
        for(int i=1;i<=n-1;i++){
            for(int j=0;j<times.length;j++){
                int a=times[j][0];
                int b=times[j][1];
                int wt=times[j][2];

                if(dis[a]!=Integer.MAX_VALUE && dis[a]+wt<dis[b]) dis[b]=dis[a]+wt;
            }
        }

        int minT=0;
        for(int i=1;i<dis.length;i++){
            if(dis[i]==Integer.MAX_VALUE) return -1;
            minT=Math.max(dis[i],minT);
        }

        return minT;

    }
}