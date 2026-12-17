class MyCalendarThree {
    private final TreeMap<Integer, Integer> delta;

    public MyCalendarThree() {
        delta = new TreeMap<>();
    }

    public int book(int startTime, int endTime) {
        // Tentatively add the event
        delta.put(startTime, delta.getOrDefault(startTime, 0) + 1);
        delta.put(endTime, delta.getOrDefault(endTime, 0) - 1);

        int active = 0;
        int ans = 0;
        for (int d : delta.values()) {
            active += d;
            ans = Math.max(ans,active);
        }

        return ans;
    }
}
/**
 * Your MyCalendarThree object will be instantiated and called as such:
 * MyCalendarThree obj = new MyCalendarThree();
 * int param_1 = obj.book(startTime,endTime);
 */