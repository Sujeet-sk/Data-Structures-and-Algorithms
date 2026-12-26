class Solution {
    static int[] parent;
    static int[] size;
    static boolean[] parity;
    public int leader(int a){
        if(parent[a]==a) return a;
        return parent[a]=leader(parent[a]);
    }
    public void union(int a, int b){
        int leaderA=leader(a);
        int leaderB=leader(b);
        if(leaderA!=leaderB){
            if(size[leaderA]>size[leaderB]){
                parent[leaderB]=leaderA;
                size[leaderA]+=size[leaderB];
                parity[b]=!parity[a];
            }
            else{
                parent[leaderA]=leaderB;
                size[leaderB]+=size[leaderA];
                parity[a]=!parity[b];
            }
        }
    }
    public boolean isBipartite(int[][] graph) {
        int n=graph.length;
        parent=new int[n];
        size=new int[n];
        parity=new boolean[n];
        for(int i=0;i<n;i++){
            parent[i]=i;
            size[i]=1;
            parity[i]=false;
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<graph[i].length;j++){
                int u=i,v=graph[i][j];             //considering only 0->1, not 1->0
                if(v>u){
                    if(leader(i)==leader(v)){        //cycle detected
                        if(parity[i]==parity[v]) return false;
                    }
                    else union(u,v);
                }
            }
        }
        return true;
    }
}