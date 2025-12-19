package search.context;

public enum SearchStrategyType {
    ALL("all"),
    ANY("any"),
    NONE("none");

    private final String value;

    SearchStrategyType(String value) {
        this.value = value;
    }

    public static SearchStrategyType fromString(String text) {
        for (SearchStrategyType type : SearchStrategyType.values()) {
            if (type.value.equalsIgnoreCase(text)) {
                return type;
            }
        }
        return ALL;
    }
}
