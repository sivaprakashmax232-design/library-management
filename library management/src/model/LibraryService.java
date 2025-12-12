
package model;

import model.Book;
import model.Loan;
import model.Member;
import repository.BookRepository;
import repository.LoanRepository;
import repository.MemberRepository;
import util.FineCalculator;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class LibraryService {
    private final BookRepository bookRepo;
    private final MemberRepository memberRepo;
    private final LoanRepository loanRepo;
    private final FineCalculator fineCalculator;
    private final int loanPeriodDays;

    public LibraryService(BookRepository bookRepo, MemberRepository memberRepo, LoanRepository loanRepo,
                          FineCalculator fineCalculator, int loanPeriodDays) {
        this.bookRepo = bookRepo;
        this.memberRepo = memberRepo;
        this.loanRepo = loanRepo;
        this.fineCalculator = fineCalculator;
        this.loanPeriodDays = loanPeriodDays; // e.g., 14 days
    }

    // Book management
    public String addBook(String title, String author, int totalCopies) {
        String id = UUID.randomUUID().toString();
        Book b = new Book(id, title, author, totalCopies);
        bookRepo.save(b);
        return id;
    }

    public boolean removeBook(String bookId) {
        // Ensure no active loans exist
        List<Loan> activeLoans = loanRepo.findActiveByBookId(bookId);
        if (!activeLoans.isEmpty()) throw new IllegalStateException("Cannot remove: active loans exist");
        return bookRepo.deleteById(bookId);
    }

    public List<Book> listBooks() { return bookRepo.findAll(); }
    public List<Book> searchBooksByTitle(String titlePart) { return bookRepo.searchByTitle(titlePart); }

    // Member management
    public String registerMember(String name, String email) {
        String id = UUID.randomUUID().toString();
        Member m = new Member(id, name, email);
        memberRepo.save(m);
        return id;
    }

    public boolean removeMember(String memberId) {
        // Ensure no active loans for member
        boolean hasActive = memberHasActiveLoans(memberId);
        if (hasActive) throw new IllegalStateException("Cannot remove: member has active loans");
        return memberRepo.deleteById(memberId);
    }

    public void deactivateMember(String memberId) {
        Member m = memberRepo.findById(memberId).orElseThrow(() -> new IllegalArgumentException("Member not found"));
        m.deactivate();
        memberRepo.save(m);
    }

    private boolean memberHasActiveLoans(String memberId) {
        List<Loan> loans = loanRepo.findByMemberId(memberId);
        for (Loan l : loans) if (!l.isReturned()) return true;
        return false;
    }

    public List<Member> listMembers() { return memberRepo.findAll(); }

    // Issue & return
    public String issueBook(String bookId, String memberId) {
        Book book = bookRepo.findById(bookId).orElseThrow(() -> new IllegalArgumentException("Book not found"));
        Member member = memberRepo.findById(memberId).orElseThrow(() -> new IllegalArgumentException("Member not found"));
        if (!member.isActive()) throw new IllegalStateException("Member inactive");
        if (book.getAvailableCopies() <= 0) throw new IllegalStateException("No copies available");

        LocalDate issueDate = LocalDate.now();
        LocalDate dueDate = issueDate.plusDays(loanPeriodDays);

        String loanId = UUID.randomUUID().toString();
        Loan loan = new Loan(loanId, bookId, memberId, issueDate, dueDate);
        loanRepo.save(loan);
        book.decrementAvailable();
        bookRepo.save(book);

        return loanId;
    }

    public double returnBook(String loanId) {
        Loan loan = loanRepo.findById(loanId).orElseThrow(() -> new IllegalArgumentException("Loan not found"));
        if (loan.isReturned()) throw new IllegalStateException("Book already returned");
        LocalDate returnDate = LocalDate.now();
        loan.markReturned(returnDate);

        // Update book availability
        Book book = bookRepo.findById(loan.getBookId()).orElseThrow(() -> new IllegalArgumentException("Book not found"));
        book.incrementAvailable();
        bookRepo.save(book);

        // Calculate fine
        return fineCalculator.calculate(loan.getDueDate(), returnDate);
    }

    // Queries
    public Optional<Loan> getLoan(String loanId) { return loanRepo.findById(loanId); }
    public List<Loan> listLoans() { return loanRepo.findAll(); }
    public List<Loan> listMemberLoans(String memberId) { return loanRepo.findByMemberId(memberId); }
}

