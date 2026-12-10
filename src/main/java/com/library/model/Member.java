package main.java.com.library.model;

public class Member {
    private final String id;
    private final String name;
    private final MemberType type;

    public Member(String id, String name, MemberType type) {
        if (id == null || id.isBlank() || name == null || name.isBlank()) {
            throw new IllegalArgumentException("Member id and name are required.");
        }
        this.id = id;
        this.name = name;
        this.type = type == null ? MemberType.STANDARD : type;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public MemberType getType() { return type; }
}
