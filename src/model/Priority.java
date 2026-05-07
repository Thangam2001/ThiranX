package model;

public enum Priority {
    P1("p1"),
    P2("p2"),
    P3("p3");

    private final String displayName;

    Priority (String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName () {
        return displayName;
    }
}
