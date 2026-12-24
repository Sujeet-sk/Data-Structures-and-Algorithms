class Solution {
    static int[] parent;
    static int[] size;
    public int find(int a){
        if(parent[a]==a) return a;
        int leader=find(parent[a]);
        parent[a]=leader;
        return leader;
    }
    public void union(int a,int b){
        int leaderA=find(a);
        int leaderB=find(b);
        if(leaderA!=leaderB){
            if(size[leaderA]>size[leaderB]){
                parent[leaderB]=leaderA;
                size[leaderA]+=size[leaderB];
            }
            else{
                parent[leaderA]=leaderB;
                size[leaderB]+=size[leaderA];
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        int n=isConnected.length;
        parent=new int[n+1];
        size=new int[n+1];
        for(int i=1;i<=n;i++) parent[i]=i;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(i!=j && isConnected[i][j]==1) union(i+1,j+1);        //connection group leaders of i+1 and j+1
            }
        }

        int count=0;
        for(int i=1;i<=n;i++){
            if(parent[i]==i) count++;
        }
        return count;
    }
}