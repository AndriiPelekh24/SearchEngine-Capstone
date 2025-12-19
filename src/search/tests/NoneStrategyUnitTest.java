package search.tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

import search.strategies.NoneStrategy;


public class NoneStrategyUnitTest {
    private NoneStrategy strategy;
    private Map<String, List<Integer>> index;

    @BeforeEach
    public void setUp() {
        strategy = new NoneStrategy();
        index = new HashMap<>();
    }

    @Test
    public void testNoneWordsFound() {
        index.put("john", Arrays.asList(0, 2));
        index.put("smith", Arrays.asList(1, 3));

        String[] query = {"john", "smith"};
        Set<Integer> result = strategy.search(query, index, 5);

        assertEquals(1, result.size());
        assertTrue(result.contains(4));
    }

    @Test
    public void testAllExcluded() {
        index.put("test", Arrays.asList(0, 1, 2, 3, 4));

        String[] query = {"test"};
        Set<Integer> result = strategy.search(query, index, 5);

        assertTrue(result.isEmpty());
    }
}
