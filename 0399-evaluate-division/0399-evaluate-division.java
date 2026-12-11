class Solution {
    class Entry{
        String v;
        double w;
        Entry(String x, double y){
            v = x;
            w = y;
        }
    }
    Set<String> set ;
    double dfs(Map<String,ArrayList<Entry>> adj, String u, String target){
        if(!adj.containsKey(u)) return -1;
        if(u.equals(target) ) return 1;

        double ans = -1;

        set.add(u);
        for(Entry e: adj.get(u)){
            String v = e.v;
            double w = e.w;
            if(set.contains(v)) continue;
            double temp = dfs(adj,v,target);
            if(temp != -1) ans = w*temp;
        }
        set.remove(u);
        return ans;
    }
    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
        Map<String,ArrayList<Entry>> adj = new HashMap<>();
        for(int i=0; i<equations.size(); i++){
            List<String> eq = equations.get(i);
            String u = eq.get(0);
            String v = eq.get(1);
            double w = values[i];
            adj.computeIfAbsent(u, k->new ArrayList<>()).add(new Entry(v,w));
            adj.computeIfAbsent(v, k->new ArrayList<>()).add(new Entry(u,1.0/w));
        }

        set = new HashSet<>();

        int l = queries.size();
        double []res = new double[l];
        for(int i=0; i<l; i++){
            List<String> q = queries.get(i);
            String u = q.get(0);
            String v = q.get(1);
            double t = dfs(adj, u, v);
            res[i] = t;
        }

        return res;
    }
}