package search.tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import search.search.Search;
import search.strategies.AllStrategy;
import search.strategies.AnyStrategy;
import search.strategies.NoneStrategy;

import java.util.*;

public class SearchUnitTest {

    private Search search;
    private ArrayList<String> data;
    private AllStrategy searchAll;
    private AnyStrategy searchAny;
    private NoneStrategy searchNone;

    @BeforeEach
    public void setUp() {
        search = new Search();
        data = new ArrayList<>();
        data.add("John Smith john@example.com");
        data.add("Jane Doe jane@example.com");
        data.add("John Doe johndoe@example.com");
        data.add("Smith Johnson smith@test.com");

        Search.buildInvertedIndex(data);

        searchAll = new AllStrategy();
        searchAny = new AnyStrategy();
        searchNone = new NoneStrategy();
    }

    @Test
    public void testBuildInvertedIndex() {
        Map<String, List<Integer>> index = Search.getInvertedIndex();

        assertNotNull(index);
        assertTrue(index.containsKey("john"));
        assertFalse(index.get("john").isEmpty());

        Set<Integer> uniqueIndices = new HashSet<>(index.get("john"));

        assertEquals(2, uniqueIndices.size());
        assertTrue(uniqueIndices.contains(0));
        assertTrue(uniqueIndices.contains(2));
    }

    @Test
    public void testSearchAll() {
        String[] query = {"john", "smith"};
        Map<String, List<Integer>> index = Search.getInvertedIndex();
        Set<Integer> result = searchAll.search(query, index, data.size());

        assertEquals(1, result.size());
        assertTrue(result.contains(0));
    }

    @Test
    public void testSearchAny() {
        String[] query = {"john", "jane"};
        Map<String, List<Integer>> index = Search.getInvertedIndex();
        Set<Integer> result = searchAny.search(query, index, data.size());

        assertEquals(3, result.size());
        assertTrue(result.contains(0));
        assertTrue(result.contains(1));
        assertTrue(result.contains(2));
    }

    @Test
    public void testSearchNone() {
        String[] query = {"john"};
        Map<String, List<Integer>> index = Search.getInvertedIndex();
        Set<Integer> result = searchNone.search(query, index, data.size());

        assertEquals(2, result.size());
        assertTrue(result.contains(1));
        assertTrue(result.contains(3));
    }
}