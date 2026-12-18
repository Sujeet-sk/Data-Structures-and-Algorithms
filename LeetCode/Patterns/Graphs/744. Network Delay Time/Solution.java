class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        int[] dis=new int[n];
        Arrays.fill(dis,Integer.MAX_VALUE);
        dis[k]=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<times.length;j++){
                int a=times[i][0];
                int b=times[i][1];
                int wt=times[i][2];

                if(dis[a]!=Integer.MAX_VALUE && dis[a]+wt<dis[b]) dis[b]=dis[a]+wt;
            }
        }

        int minT=0;
        for(int i=0;i<dis.length;i++){
            if(dist[i]==Intdger.MAX_VALUE) return -1;
            minT=Math.max(dis[i],minT);
        }

    }
}