package search.context;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class SearchContext {
    private SearchStrategy searchStrategy;
    public void setStrategy(SearchStrategyType searchStrategyType) {
        searchStrategy = SearchFactory.createStrategy(searchStrategyType);
    }
    public Set<Integer> executeSearch(String[] queries, Map<String, List<Integer>> invertedIndex, int size ) {
            return searchStrategy.search(queries, invertedIndex, size);
    }
}
