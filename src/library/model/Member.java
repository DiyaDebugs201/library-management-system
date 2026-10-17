package library.model;

public abstract class Member {
    private final String id;
    private final String name;

    protected Member(String id, String name) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Member ID cannot be blank.");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Member name cannot be blank.");
        this.id = id.trim();
        this.name = name.trim();
    }

    public String getId() { return id; }
    public String getName() { return name; }

    public abstract int getBorrowingLimit();

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{id='" + id + "', name='" + name
                + "', borrowingLimit=" + getBorrowingLimit() + "}";
    }
}
