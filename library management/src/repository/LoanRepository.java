package repository;

import model.Loan;

import java.util.*;
import java.util.stream.Collectors;

public class LoanRepository {
    private final Map<String, Loan> loans = new LinkedHashMap<>();

    public Optional<Loan> findById(String id) { return Optional.ofNullable(loans.get(id)); }
    public List<Loan> findAll() { return new ArrayList<>(loans.values()); }

    public void save(Loan loan) { loans.put(loan.getId(), loan); }

    public List<Loan> findByMemberId(String memberId) {
        return loans.values().stream().filter(l -> l.getMemberId().equals(memberId)).collect(Collectors.toList());
    }

    public List<Loan> findActiveByBookId(String bookId) {
        return loans.values().stream().filter(l -> l.getBookId().equals(bookId) && !l.isReturned()).collect(Collectors.toList());
    }
}
