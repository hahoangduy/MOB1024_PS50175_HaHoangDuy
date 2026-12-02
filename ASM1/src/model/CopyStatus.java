
package model;

public enum CopyStatus {
    GOOD("Con tot"),
    DAMAGED("Hu hong"),
    LOST("Mat");

    private String displayName;

    CopyStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
