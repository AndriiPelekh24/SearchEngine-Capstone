package search.tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import search.context.SearchContext;
import search.context.SearchStrategyType;

import java.util.*;


public class SearchContextUnitTest {
    private SearchContext searchContext;
    private Map<String, List<Integer>> index;

    @BeforeEach
    public void setUp() {
        searchContext = new SearchContext();
        index = new HashMap<>();
        index.put("john", Arrays.asList(0, 2));
        index.put("jane", Arrays.asList(1));
    }

    @Test
    public void setStrategyAnyTest() {
        searchContext.setStrategy(SearchStrategyType.ANY);
        String[] query = {"john", "jane"};

        Set<Integer> result = searchContext.executeSearch(query, index, 5);

        assertEquals(3, result.size());
        assertTrue(result.contains(0));
        assertTrue(result.contains(1));
        assertTrue(result.contains(2));
    }
}