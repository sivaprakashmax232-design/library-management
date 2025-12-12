package model;

import java.time.LocalDate;
import java.util.Objects;

public class Loan {
	private final String id;
	private final String bookId;
	private final String memberId;
	private final LocalDate issueDate;
	private final LocalDate dueDate;
	private LocalDate returnDate;

	public Loan(String id, String bookId, String memberId, LocalDate issueDate, LocalDate dueDate) {
		this.id = id;
		this.bookId = bookId;
		this.memberId = memberId;
		this.issueDate = issueDate;
		this.dueDate = dueDate;
		this.returnDate = null;
	}

	public String getId() { return id; }
	public String getBookId() { return bookId; }
	public String getMemberId() { return memberId; }
	public LocalDate getIssueDate() { return issueDate; }
	public LocalDate getDueDate() { return dueDate; }
	public LocalDate getReturnDate() { return returnDate; }

	public boolean isReturned() { return returnDate != null; }

	public void markReturned(LocalDate returnDate) {
		if (this.returnDate != null) throw new IllegalStateException("Loan already returned");
		this.returnDate = returnDate;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (!(o instanceof Loan)) return false;
		Loan loan = (Loan) o;
		return Objects.equals(id, loan.id);
	}

	@Override
	public int hashCode() { return Objects.hash(id); }

	@Override
	public String toString() {
		return String.format("Loan{id=%s, bookId=%s, memberId=%s, issue=%s, due=%s, return=%s}",
				id, bookId, memberId, issueDate, dueDate, returnDate);
	}
}
package model;

import java.time.LocalDate;
import java.util.Objects;

public class Loan {
	private final String id;
	private final String bookId;
	private final String memberId;
	private final LocalDate issueDate;
	private final LocalDate dueDate;
	private LocalDate returnDate;

	public Loan(String id, String bookId, String memberId, LocalDate issueDate, LocalDate dueDate) {
		this.id = id;
		this.bookId = bookId;
		this.memberId = memberId;
		this.issueDate = issueDate;
		this.dueDate = dueDate;
		this.returnDate = null;
	}

	public String getId() { return id; }
	public String getBookId() { return bookId; }
	public String getMemberId() { return memberId; }
	public LocalDate getIssueDate() { return issueDate; }
	public LocalDate getDueDate() { return dueDate; }
	public LocalDate getReturnDate() { return returnDate; }

	public boolean isReturned() { return returnDate != null; }

	public void markReturned(LocalDate returnDate) {
		if (this.returnDate != null) throw new IllegalStateException("Loan already returned");
		this.returnDate = returnDate;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (!(o instanceof Loan)) return false;
		Loan loan = (Loan) o;
		return Objects.equals(id, loan.id);
	}

	@Override
	public int hashCode() { return Objects.hash(id); }

	@Override
	public String toString() {
		return String.format("Loan{id=%s, bookId=%s, memberId=%s, issue=%s, due=%s, return=%s}",
				id, bookId, memberId, issueDate, dueDate, returnDate);
	}
}


