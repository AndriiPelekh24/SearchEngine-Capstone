package search.context;

import search.strategies.AllStrategy;
import search.strategies.AnyStrategy;
import search.strategies.NoneStrategy;

public class SearchFactory {

    public static SearchStrategy createStrategy(SearchStrategyType strategyType) {
        try {
            return switch (strategyType) {
                case ALL -> new AllStrategy();
                case ANY -> new AnyStrategy();
                case NONE -> new NoneStrategy();
            };
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid strategy: " + strategyType +
                    ". Available strategies: ALL, ANY, NONE");
        }
    }
}