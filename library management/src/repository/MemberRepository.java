package repository;

import model.Member;
import java.util.*;

public class MemberRepository {
    private final Map<String, Member> members = new HashMap<>();

    public Optional<Member> findById(String id) { return Optional.ofNullable(members.get(id)); }
    public List<Member> findAll() { return new ArrayList<>(members.values()); }

    public void save(Member member) { members.put(member.getId(), member); }
    public boolean deleteById(String id) { return members.remove(id) != null; }
}
