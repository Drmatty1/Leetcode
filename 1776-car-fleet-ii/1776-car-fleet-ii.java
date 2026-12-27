class Solution {
    double inf = 1e9;
    public double[] getCollisionTimes(int[][] cars) {
        int n = cars.length;

        double[] ans = new double[n];
        Arrays.fill(ans, -1);
        Stack<Integer> s = new Stack<>();

        for(int i=n-1; i>=0; i--){
        
            while (!s.isEmpty()) {

                int j = s.peek();

                double currSpeed = cars[i][1];
                double nextSpeed = cars[j][1];

                // Cannot catch this car
                if (currSpeed <= nextSpeed) {
                    s.pop();
                    continue;
                }

                double t = (double)(cars[j][0] - cars[i][0])
                         / (currSpeed - nextSpeed);

                // Candidate is valid
                if (ans[j] == -1 || t <= ans[j]) {
                    ans[i] = t;
                    break;
                }

                // Candidate collides before we reach it
                s.pop();
            }

            s.add(i);
        }

        return ans;
    }
}