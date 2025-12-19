package search.strategies;


import search.context.SearchStrategy;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class AnyStrategy implements SearchStrategy {
    @Override
    public Set<Integer> search(String[] queryWords, Map<String, List<Integer>> invertedIndex, int totalSize) {
        Set<Integer> result = new HashSet<>();

        for (String word : queryWords) {
            if (invertedIndex.containsKey(word)) {
                result.addAll(invertedIndex.get(word));
            }
        }

        return result;
    }
}