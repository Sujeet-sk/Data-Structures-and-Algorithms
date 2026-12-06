class Triplet{
    int row;
    int col;
    int dis;
    Triplet(int row,int col,int dis){
        this.row=row;
        this.col=col;
        this.dis=dis;
    }
}
class Solution {
    public int minimumEffortPath(int[][] heights) {
        int m=heights.length,n=heights[0].length;
        int[][] efforts=new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(i==0 && j==0) efforts[i][j]=0;
                else efforts[i][j]=Integer.MAX_VALUE;
            }
        }
        
        PriorityQueue<Triplet>pq=new PriorityQueue<>((a,b)->Integer.compare(a.dis,b.dis));
        pq.add(new Triplet(0,0,0));
        while(pq.size()>0){
            Triplet front=pq.remove();
            int row=front.row;
            int col=front.col;
            int dis=front.dis;
            if(row==m-1 && col==n-1) break;
            if(row>0){
                int e=Math.abs(heights[row-1][col]-heights[row][col]);
                e=Math.max(e,dis);
                if(e<efforts[row-1][col]){
                    efforts[row-1][col]=e;
                    pq.add(new Triplet(row-1,col,e));
                }
            }
            if(col>0){
                int e=Math.abs(heights[row][col-1]-heights[row][col]);
                e=Math.max(e,dis);
                if(e<efforts[row][col-1]){
                    efforts[row][col-1]=e;
                    pq.add(new Triplet(row,col-1,e));
                }
            }
            if(row+1<m){
                int e=Math.abs(heights[row+1][col]-heights[row][col]);
                e=Math.max(e,dis);
                if(e<efforts[row+1][col]){
                    efforts[row+1][col]=e;
                    pq.add(new Triplet(row+1,col,e));
                }
            }
            if(col+1<n){
                int e=Math.abs(heights[row][col+1]-heights[row][col]);
                e=Math.max(e,dis);
                if(e<efforts[row][col+1]){
                    efforts[row][col+1]=e;
                    pq.add(new Triplet(row,col+1,e));
                }
            }
        }
        return efforts[m-1][n-1];
    }
}