package search.strategies;

import search.context.SearchStrategy;

import java.util.*;

public class AllStrategy implements SearchStrategy {
    @Override
    public Set<Integer> search(String[] queryWords, Map<String, List<Integer>> invertedIndex, int totalSize) {
        Set<Integer> result = null;

        for (String word : queryWords) {
            if (invertedIndex.containsKey(word)) {
                Set<Integer> wordIndices = new HashSet<>(invertedIndex.get(word));

                if (result == null) {
                    result = wordIndices;
                } else {
                    result.retainAll(wordIndices);
                }
            } else {
                return new HashSet<>();
            }
        }

        return result != null ? result : new HashSet<>();
    }
}