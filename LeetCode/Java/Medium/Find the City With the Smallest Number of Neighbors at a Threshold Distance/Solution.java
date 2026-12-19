class Solution {
    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
        int[][] dist=new int[n][n];
        for(int[] ele:dist) Arrays.fill(ele,Integer.MAX_VALUE);
        for(int[] arr:edges){
            int u=arr[0];
            int v=arr[1];
            int wt=arr[2];
            dist[u][v]=wt;
            dist[v][u]=wt;
        }

        //Floyd's Warshall
        for(int k=0;k<n;k++){
            for(int i=0;i<n;i++){
                for(int j=0;j<n;j++){
                    if(dist[i][k]!=Integer.MAX_VALUE && dist[k][j]!=Integer.MAX_VALUE){
                        dist[i][j]=Math.min(dist[i][j],dist[i][k]+dist[k][j]);
                    }
                }
            }
        }

        for(int[] row : dist){
    System.out.println(Arrays.toString(row));
}
        int minCity=-1;
        int minCount=Integer.MAX_VALUE;
        for(int i=0;i<dist.length;i++){
            int count=0;
            for(int j=0;j<dist[0].length;j++){
                if(i==j) continue;
                if(dist[i][j]<=distanceThreshold) count++;
            }
            System.out.println("City: " + i + " Count: " + count);
            if(count<=minCount){
                minCount=count;
                minCity=i;
            }
        }

        return minCity;
    }
}