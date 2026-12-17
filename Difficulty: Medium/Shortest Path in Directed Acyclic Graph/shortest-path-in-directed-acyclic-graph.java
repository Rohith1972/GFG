class Solution {
    public ArrayList<Integer> shortestPath(int V, int[][] edges) {
        // Code here
        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();
        for(int i=0;i<V;i++){
            adj.add(new ArrayList<Pair>());
        }
        for(int i=0;i<edges.length;i++){
            int u = edges[i][0];
            int v = edges[i][1];
            int wt = edges[i][2];
            adj.get(u).add(new Pair(v,wt));
        }
        boolean visited[] = new boolean[V];
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<V;i++){
            if(!visited[i]){
                topoSort(i,adj,visited,st);
            }
        }
        int[] dist = new int[V];
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[0] = 0;
        while(!st.isEmpty()){
            int node = st.pop();
            if(dist[node] != Integer.MAX_VALUE){
                for(Pair i : adj.get(node)){
                    int v = i.first;
                    int wt = i.second;
                    if(dist[node]+wt < dist[v]){
                        dist[v] = dist[node]+wt;
                    }
                }
            }
        }
        ArrayList<Integer> result = new ArrayList<>();
        for(int i=0;i<V;i++){
            if(dist[i] == Integer.MAX_VALUE){
                result.add(-1);
                continue;
            }
            result.add(dist[i]);
        }
        return result;
    }
    private void topoSort(int src,ArrayList<ArrayList<Pair>> adj,
    boolean visited[],Stack<Integer> st){
        visited[src] = true;
        for(Pair i : adj.get(src)){
            int v = i.first;
            if(!visited[v]){
                topoSort(v,adj,visited,st);
            }
        }
        st.push(src);
    }
}
class Pair{
    int first;
    int second;
    Pair(int first,int second){
        this.first = first;
        this.second = second;
    }
}