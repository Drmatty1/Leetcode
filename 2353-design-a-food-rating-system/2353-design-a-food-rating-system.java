class FoodRatings {
    private record Entry(int rating, String food) {}

    private final Map<String, String> foodToCuisine = new HashMap<>();
    private final Map<String, Integer> foodToRating = new HashMap<>();
    private final Map<String, TreeSet<Entry>> cuisineSets = new HashMap<>();

    public FoodRatings(String[] foods, String[] cuisines, int[] ratings) {
        for (int i = 0; i < foods.length; i++) {
            String food = foods[i];
            String cuisine = cuisines[i];
            int rating = ratings[i];

            foodToCuisine.put(food, cuisine);
            foodToRating.put(food, rating);

            cuisineSets
                .computeIfAbsent(cuisine, k -> new TreeSet<>(
                    (a, b) -> a.rating != b.rating
                        ? Integer.compare(b.rating, a.rating)
                        : a.food.compareTo(b.food)
                ))
                .add(new Entry(rating, food));
        }
    }

    public void changeRating(String food, int newRating) {
        int oldRating = foodToRating.put(food, newRating);
        if (oldRating == newRating) {
            return;
        }

        TreeSet<Entry> set = cuisineSets.get(foodToCuisine.get(food));
        set.remove(new Entry(oldRating, food));
        set.add(new Entry(newRating, food));
    }

    public String highestRated(String cuisine) {
        return cuisineSets.get(cuisine).first().food;
    }
}
/**
 * Your FoodRatings object will be instantiated and called as such:
 * FoodRatings obj = new FoodRatings(foods, cuisines, ratings);
 * obj.changeRating(food,newRating);
 * String param_2 = obj.highestRated(cuisine);
 */