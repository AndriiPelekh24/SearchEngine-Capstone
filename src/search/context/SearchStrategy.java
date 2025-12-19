package search.context;

import java.util.*;

public interface SearchStrategy {
    Set<Integer> search(String[] queryWords, Map<String, List<Integer>> invertedIndex, int totalSize);
}
