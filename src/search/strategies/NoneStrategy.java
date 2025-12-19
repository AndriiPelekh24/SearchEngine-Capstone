package search.strategies;

import search.context.SearchStrategy;

import java.util.*;

public class NoneStrategy implements SearchStrategy {
    @Override
    public Set<Integer> search(String[] queryWords, Map<String, List<Integer>> invertedIndex, int totalSize) {
        Set<Integer> excludeIndices = new HashSet<>();

        for (String word : queryWords) {
            if (invertedIndex.containsKey(word)) {
                excludeIndices.addAll(invertedIndex.get(word));
            }
        }

        Set<Integer> result = new HashSet<>();
        for (int i = 0; i < totalSize; i++) {
            if (!excludeIndices.contains(i)) {
                result.add(i);
            }
        }

        return result;
    }
}