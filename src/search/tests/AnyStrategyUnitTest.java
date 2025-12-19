package search.tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import search.strategies.AllStrategy;
import search.strategies.AnyStrategy;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class AnyStrategyUnitTest {

    private AnyStrategy strategy;
    private Map<String, List<Integer>> index;

    @BeforeEach
    public void setUp() {
        strategy = new AnyStrategy();
        index = new HashMap<>();
    }

    @Test
    public void testAnyWordsFound() {
        index.put("john", Arrays.asList(0, 2, 5));
        index.put("smith", Arrays.asList(1, 3));

        String[] query = {"john", "smith"};
        Set<Integer> result = strategy.search(query, index, 10);

        assertEquals(5, result.size());
        assertTrue(result.contains(0));
        assertTrue(result.contains(1));
        assertTrue(result.contains(2));
        assertTrue(result.contains(3));
        assertTrue(result.contains(5));
    }

    @Test
    public void testSingleWordFound() {
        index.put("john", Arrays.asList(0, 2));

        String[] query = {"john"};
        Set<Integer> result = strategy.search(query, index, 10);

        assertEquals(2, result.size());
        assertTrue(result.contains(0));
        assertTrue(result.contains(2));
    }

    @Test
    public void testNoWordsFound() {
        index.put("john", Arrays.asList(0, 2));

        String[] query = {"nonexistent"};
        Set<Integer> result = strategy.search(query, index, 10);

        assertTrue(result.isEmpty());
    }
}