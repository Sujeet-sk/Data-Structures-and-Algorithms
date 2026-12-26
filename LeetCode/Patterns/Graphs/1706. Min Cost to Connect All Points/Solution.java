class Triplet{
    int u;
    int v;
    int cost;
    Triplet(int u,int v,int cost){
        this.u=u;
        this.v=v;
        this.cost=cost;
    }
}
class Solution {
    static int[] parent;
    static int[] size;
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
            }
            else{
                parent[leaderA]=leaderB;
                size[leaderB]+=size[leaderA];
            }
        }
    }
    public int minCostConnectPoints(int[][] points) {
        int n=points.length;
        parent=new int[n];
        size=new int[n];
        for(int i=0;i<n;i++){
            parent[i]=i;
            size[i]=1;
        }
        PriorityQueue<Triplet>pq=new PriorityQueue<>((a,b)->Integer.compare(a.cost,b.cost));
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                int x1=points[i][0],y1=points[i][1];
                int x2=points[j][0],y2=points[j][1];
                int dis=Math.abs(x1-x2)+Math.abs(y1-y2);
                pq.add(new Triplet(i,j,dis));
            }
        }
        int minCost=0;
        while(pq.size()>0){
            Triplet front=pq.remove();
            int u=front.u;
            int v=front.v;
            int cost=front.cost;
            if(leader(u)!=leader(v)) {
                minCost+=cost;
                union(u,v);
            }
        }

        return minCost;
    }
}