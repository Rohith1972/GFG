class Solution {
    public String findOrder(String[] words) {
        // code here
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<26;i++){
            adj.add(new ArrayList<>());
        }
        int cnt = 0;
        boolean[] present = new boolean[26];
        for(int i=0;i<words.length;i++){
            String s = words[i];
            for(int j=0;j<s.length();j++){
                if(!present[s.charAt(j)-'a']){
                    present[s.charAt(j)-'a'] = true;
                    cnt++;
                }
            }
        }
        for(int i=0;i<words.length-1;i++){
            String s1 = words[i];
            String s2 = words[i+1];
            int len = Math.min(s1.length(),s2.length());
            for(int ptr=0;ptr<len;ptr++){
                if(s1.charAt(ptr) != s2.charAt(ptr)){
                    adj.get(s1.charAt(ptr)-'a').add(s2.charAt(ptr)-'a');
                    break;
                }
            }
        }
        ArrayList<Integer> topo = bfs(adj,present);
        StringBuilder sb = new StringBuilder();
        if(cnt == topo.size()){
            for(int i=0;i<topo.size();i++){
                sb.append((char)(topo.get(i)+'a'));
            }
            return sb.toString();
        }
        return new String("");
    }
    private ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj,boolean[] present){
        int[] indegree = new int[26];
        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i<26;i++){
            for(int j : adj.get(i)){
                indegree[j]++;
            }
        }
        for(int i=0;i<26;i++){
            if(indegree[i] == 0 && present[i]){
                q.add(i);
            }
        }
        ArrayList<Integer> topo = new ArrayList<>();
        while(!q.isEmpty()){
            int node = q.poll();
            topo.add(node);
            for(int j : adj.get(node)){
                indegree[j]--;
                if(indegree[j] == 0 && present[j]){
                    q.add(j);
                }
            }
        }
        return topo;
    }
}










