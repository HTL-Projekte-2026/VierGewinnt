public enum Stone {
    RED,
    YELLOW,
    WINNING_RED,
    WINNING_YELLOW,
    NONE,
    ;

    @Override
    public String toString() {
        return switch (this){
            case RED-> "r";
            case WINNING_RED-> "R";
            case YELLOW-> "y";
            case WINNING_YELLOW-> "Y";
            case NONE -> "#";
        };
    }
}
