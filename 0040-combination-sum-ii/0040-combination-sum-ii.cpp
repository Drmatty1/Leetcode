class Solution {
public:
    void solve( int i, vector<int>& candidates,  int target, vector<int> &temp, set<vector<int>> &ans ){
        if( i == candidates.size() ){
            if( target == 0 ){
                vector<int> b(temp.begin(), temp.end());
                sort(b.begin(),b.end());
                ans.insert(b);
            }
            return ;
        }
        if( target < 0 ) return;

        temp.push_back(candidates[i]);
        solve( i+1 ,candidates, target-candidates[i], temp, ans );
        temp.pop_back();

        int j = i+1;
        while(j<candidates.size() && candidates[j] == candidates[j-1])
            j++;
        solve( j,candidates, target, temp, ans );
        return ;
    }
    vector<vector<int>> combinationSum2(vector<int>& candidates, int target) {
        sort(candidates.begin(),candidates.end());
        set<vector<int>> ans;
        vector<int> temp;
        solve( 0, candidates, target, temp, ans);

        return vector<vector<int>> (ans.begin(), ans.end());
    }
};