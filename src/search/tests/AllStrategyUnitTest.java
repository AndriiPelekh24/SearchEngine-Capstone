package search.tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import search.strategies.AllStrategy;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AllStrategyUnitTest {

    private AllStrategy strategy;
    private Map<String, List<Integer>> index;

    @BeforeEach
    public void setUp() {
        strategy = new AllStrategy();
        index = new HashMap<>();
    }

    @Test
    public void testAllWordsFound() {
        index.put("john", Arrays.asList(0, 2, 5));
        index.put("smith", Arrays.asList(0, 2));

        String[] query = {"john", "smith"};
        Set<Integer> result = strategy.search(query, index, 10);

        assertEquals(2, result.size());
        assertTrue(result.contains(0));
        assertTrue(result.contains(2));
    }

    @Test
    public void testWordNotFound() {
        index.put("john", Arrays.asList(0, 2));

        String[] query = {"john", "nonexistent"};
        Set<Integer> result = strategy.search(query, index, 10);

        assertTrue(result.isEmpty());
    }

}
