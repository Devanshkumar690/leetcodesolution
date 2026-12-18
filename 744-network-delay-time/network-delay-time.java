class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
       ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

       for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
       }
       for(int i = 0 ; i< times.length;i++){
           int s = times[i][0];
           int d = times[i][1];
           int wt = times[i][2];
           //convert into 0->n
           adj.get(s-1).add(new int[]{d-1,wt}); 
       }

        PriorityQueue<int[]> pq =
                new PriorityQueue<>(
                      (a, b) -> Integer.compare(a[0], b[0])
        );
        
        //{m,n} === m -> distance from source
                //  n -> node
        
        
        int[] dist = new int[n];
        
        Arrays.fill(dist, Integer.MAX_VALUE);
        int src = k-1;
        dist[src] = 0;
        
        pq.offer(new int[]{0,src});
        
        while(!pq.isEmpty()){
            
            int[] p = pq.poll();
            
            int d = p[0];
            int node = p[1];
            
            if(d > dist[node]){
                //old value means bigger value
                continue;
            }
            
            for(int j = 0 ; j<adj.get(node).size();j++){
                
                int[] edge = adj.get(node).get(j);

                int neigh = edge[0];
                int wt = edge[1];
                
                if(d+wt < dist[neigh]){
                    dist[neigh] = wt+d;
                    pq.offer(new int[]{d+wt,neigh});
                }
            }
        }
        
        int max = 0;

        for (int num : dist) {
           if(num == Integer.MAX_VALUE){
            return -1;
           }
           max=Math.max(max,num);
        }
        

        return max; 


    }
}