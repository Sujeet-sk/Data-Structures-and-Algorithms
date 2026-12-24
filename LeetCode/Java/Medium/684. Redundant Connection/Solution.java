class Solution {
    static int[] parent;
    static int[] size;
    public int find(int a){
        if(parent[a]==a) return a;
        return parent[a]=find(parent[a]);
    }
    public void union(int a, int b){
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
    public int[] findRedundantConnection(int[][] edges) {
        int n=edges.length;
        int[] ans=new int[2];
        parent=new int[n+1];
        size=new int[n+1];
        for(int i=1;i<=n;i++){
            parent[i]=i;
            size[i]=1;
        }
        for(int i=0;i<n;i++){
            int u=edges[i][0], v=edges[i][1];
            if(find(u)==find(v)){         //cycle detected
                ans[0]=u;
                ans[1]=v;
            }               
            else union(u,v);
        }
        return ans;
    }
}