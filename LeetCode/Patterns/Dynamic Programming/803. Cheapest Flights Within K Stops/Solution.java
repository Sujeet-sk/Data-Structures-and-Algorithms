class Pair{
    int dst;
    int price;
    Pair(int dst,int price){
        this.dst=dst;
        this.price=price;
    }
}
class Triplet{
    int src;
    int cost;
    int stops;
    Triplet(int src,int cost,int stops){
        this.src=src;
        this.cost=cost;
        this.stops=stops;
    }
}
class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        List<List<Pair>>al=new ArrayList<>();
        for(int i=0;i<n;i++) al.add(new ArrayList<>());
        for(int i=0;i<flights.length;i++){
            int a=flights[i][0],b=flights[i][1],p=flights[i][2];
            al.get(a).add(new Pair(b,p));
        }

        int[] ans=new int[n];
        Arrays.fill(ans,Integer.MAX_VALUE);
        ans[src]=0;

        PriorityQueue<Triplet>pq=new PriorityQueue<>((a,b)->Integer.compare(a.stops,b.stops));
        pq.add(new Triplet(src,0,0));
        while(pq.size()>0){
            Triplet front=pq.remove();
            int node=front.src,price=front.cost,stops=front.stops;
            if(node==dst) return ans[node];
            if(stops==k+1) continue;
            for(Pair p:al.get(node)){
                int tprice=price+p.price;
                if(tprice<ans[p.dst]){
                    ans[p.dst]=tprice;
                    pq.add(new Triplet(p.dst,tprice,stops+1));
                }
            }
        }
        return ans[dst]==Integer.MAX_VALUE?-1:ans[dst];

    }
}