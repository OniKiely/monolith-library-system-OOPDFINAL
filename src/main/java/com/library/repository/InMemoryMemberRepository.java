package main.java.com.library.repository;

import main.java.com.library.model.Member;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryMemberRepository implements MemberRepository {
    private final Map<String, Member> members = new ConcurrentHashMap<>();

    public void save(Member member) {
        members.put(member.getId(), member);
    }

    public Optional<Member> findById(String id) {
        return Optional.ofNullable(members.get(id));
    }
}
