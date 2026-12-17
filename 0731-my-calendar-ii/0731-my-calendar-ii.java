class MyCalendarTwo {
    private final List<int[]> bookings;
    private final List<int[]> overlaps;

    public MyCalendarTwo() {
        bookings = new ArrayList<>();
        overlaps = new ArrayList<>();
    }

    public boolean book(int startTime, int endTime) {
        // 1. If it touches any already double-booked region, it would cause a triple booking
        for (int[] ov : overlaps) {
            if (startTime < ov[1] && ov[0] < endTime) {
                return false;
            }
        }

        // 2. Safe to book: record any new double-booked intersections
        for (int[] b : bookings) {
            if (startTime < b[1] && b[0] < endTime) {
                overlaps.add(new int[]{
                    Math.max(startTime, b[0]),
                    Math.min(endTime, b[1])
                });
            }
        }

        // 3. Commit the booking
        bookings.add(new int[]{startTime, endTime});
        return true;
    }
}
/**
class MyCalendarTwo {
    private final TreeMap<Integer, Integer> delta;

    public MyCalendarTwo() {
        delta = new TreeMap<>();
    }

    public boolean book(int startTime, int endTime) {
        // Tentatively add the event
        delta.put(startTime, delta.getOrDefault(startTime, 0) + 1);
        delta.put(endTime, delta.getOrDefault(endTime, 0) - 1);

        int active = 0;
        for (int d : delta.values()) {
            active += d;
            if (active >= 3) {
                // Roll back and clean up zero entries
                delta.put(startTime, delta.get(startTime) - 1);
                if (delta.get(startTime) == 0) delta.remove(startTime);

                delta.put(endTime, delta.get(endTime) + 1);
                if (delta.get(endTime) == 0) delta.remove(endTime);

                return false;
            }
        }

        return true;
    }
}

 */