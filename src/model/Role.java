package model;

public enum Role {
    MANAGER("manager"),
    EMPLOYEE("employee");

    private final String displayName;

    Role(String displayName){
        this.displayName=displayName;
    }

    public String getDisplayName () {
        return displayName;
    }
}
