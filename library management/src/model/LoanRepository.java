

package model;

import model.Loan;
import java.util.*;

public class LoanRepository {
    private final Map<String, Loan> loans = new HashMap<>();

    public Optional<Loan> findById(String id) { return Optional.ofNullable(loans.get(id)); }
    public List<Loan> findAll() { return new ArrayList<>(loans.values()); }

    public void save(Loan loan) { loans.put(loan.getId(), loan); }

    public List<Loan> findByMemberId(String memberId) {
        List<Loan> res = new ArrayList<>();
        for (Loan l : loans.values()) {
            if (l.getMemberId().equals(memberId)) res.add(l);
        }
        return res;
    }

    public List<Loan> findActiveByBookId(String bookId) {
        List<Loan> res = new ArrayList<>();
        for (Loan l : loans.values()) {
            if (l.getBookId().equals(bookId) && !l.isReturned()) res.add(l);
        }
        return res;
    }
}

