import java.util.*;

class Solution {
    public List<String> findAllRecipes(String[] recipes, List<List<String>> ingredients, String[] supplies) {
        
        // Maps each ingredient -> list of recipes that require it
        Map<String, List<String>> adj = new HashMap<>();
        // Tracks how many unfulfilled ingredients each recipe still needs
        Map<String, Integer> inDegree = new HashMap<>();

        for (int i = 0; i < recipes.length; i++) {
            String recipe = recipes[i];
            List<String> reqs = ingredients.get(i);
            inDegree.put(recipe, reqs.size());

            for (String ing : reqs) {
                adj.computeIfAbsent(ing, k -> new ArrayList<>()).add(recipe);
            }
        }

        Queue<String> queue = new ArrayDeque<>();
        for (String supply : supplies) {
            queue.offer(supply);
        }

        List<String> result = new ArrayList<>();
        while (!queue.isEmpty()) {
            String curr = queue.poll();

            if (!adj.containsKey(curr)) {
                continue;
            }

            for (String nextRecipe : adj.get(curr)) {
                int remaining = inDegree.get(nextRecipe) - 1;
                inDegree.put(nextRecipe, remaining);

                if (remaining == 0) {
                    result.add(nextRecipe);
                    queue.offer(nextRecipe); // Now usable as an ingredient
                }
            }
        }

        return result;
    }
}
