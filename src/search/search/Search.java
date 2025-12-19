package search.search;

import search.context.SearchContext;
import search.context.SearchStrategyType;

import java.util.*;

public class Search {
    static Scanner scanner = new Scanner(System.in);
    public static Map<String, List<Integer>> invertedIndex = new HashMap<>();
    public static void buildInvertedIndex(ArrayList<String> names) {
        for (int i = 0; i < names.size(); i++) {
            String[] words = names.get(i).split("\\s+");

            for (String word : words) {
                String lowerWord = word.toLowerCase();

                if (!invertedIndex.containsKey(lowerWord)) {
                    invertedIndex.put(lowerWord, new ArrayList<>());
                }

                invertedIndex.get(lowerWord).add(i);
            }
        }
    }

    public static Map<String, List<Integer>> getInvertedIndex() {
        return invertedIndex;
    }

    public static void searchEngine(ArrayList<String> list) {
        System.out.println("\nSelect a matching strategy: ALL, ANY, NONE");
        String strategyType = scanner.nextLine();

        System.out.println("\nEnter a name or email to search all suitable people.");
        String query = scanner.nextLine();

        try {
            SearchContext context = new SearchContext();
            context.setStrategy(SearchStrategyType.fromString(strategyType));

            String[] queryWords = query.toLowerCase().split("\\s+");
            Set<Integer> resultIndices = context.executeSearch(queryWords, invertedIndex, list.size());

            if (!resultIndices.isEmpty()) {
                System.out.println(resultIndices.size() + " persons found:");
                for (Integer index : resultIndices) {
                    System.out.println(list.get(index));
                }
            } else {
                System.out.println("No matching people found.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid strategy! Please choose ALL, ANY, or NONE.");
        }
    }
}
