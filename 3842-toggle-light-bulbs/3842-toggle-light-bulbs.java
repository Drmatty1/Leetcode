class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        
        boolean[] arr = new boolean[101];
        for(int e: bulbs ){
            arr[e] = !arr[e];
        }

        List<Integer> l = new ArrayList<>();
        for(int i=1; i<=100; i++){
            if(arr[i]) l.add(i);
        }

        return l;
    }
}