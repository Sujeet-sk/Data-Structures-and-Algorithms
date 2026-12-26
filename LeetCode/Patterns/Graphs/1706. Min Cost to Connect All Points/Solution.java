class Triplet{
    int node;
    int parent;
    int cost;
    Triplet(int node,int parent,int cost){
        this.node=node;
        this.parent=parent;
        this.cost=cost;
    }
}
class Solution {
    public int minCostConnectPoints(int[][] points) {
        PriorityQueue<Triplet>pq=new PriorityQueue<>((a,b)->Integer.compare(a.cost,b.cost));
        pq.add(new Triplet(0,-1,0));
        int minCost=0;
        int n=points.length;
        boolean[] visited=new boolean[n];
        while(pq.size()>0){
            Triplet front=pq.remove();
            int node=front.node;
            int parent=front.parent;
            int cost=front.cost;
            if(visited[node]==true) continue;
            minCost+=cost;
            visited[node]=true;
            for(int i=0;i<n;i++){
                if(visited[i]==true) continue;
                int x1=points[node][0],y1=points[node][1];
                int x2=points[i][0],y2=points[i][1];
                int dist=Math.abs(x1-x2)+Math.abs(y1-y2);
                pq.add(new Triplet(i,node,dist));
            }
        }
        return minCost;
    }
}