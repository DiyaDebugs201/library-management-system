package library.model;

public class FacultyMember extends Member {
    public FacultyMember(String id, String name) {
        super(id, name);
    }

    @Override
    public int getBorrowingLimit() {
        return 5;
    }
}
