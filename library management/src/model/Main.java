package model;

import repository.BookRepository;
import repository.MemberRepository;
import repository.LoanRepository;
import service.LibraryService;
import util.FineCalculator;

import java.util.List;
import java.util.Scanner;
import model.Book;
import model.Member;
import model.Loan;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        BookRepository bookRepo = new BookRepository();
        MemberRepository memberRepo = new MemberRepository();
        LoanRepository loanRepo = new LoanRepository();
        FineCalculator fineCalculator = new FineCalculator(5.0); // 5 per day
        LibraryService service = new LibraryService(bookRepo, memberRepo, loanRepo, fineCalculator, 14);

        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1": addBook(service); break;
                    case "2": removeBook(service); break;
                    case "3": listBooks(service); break;
                    case "4": registerMember(service); break;
                    case "5": removeMember(service); break;
                    case "6": listMembers(service); break;
                    case "7": issueBook(service); break;
                    case "8": returnBook(service); break;
                    case "9": listLoans(service); break;
                    case "0": running = false; break;
                    default: System.out.println("Invalid choice.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
            System.out.println();
        }
        System.out.println("Goodbye.");
    }

    private static void printMenu() {
        System.out.println("=== Library Management ===");
        System.out.println("1. Add Book");
        System.out.println("2. Remove Book");
        System.out.println("3. List Books");
        System.out.println("4. Register Member");
        System.out.println("5. Remove Member");
        System.out.println("6. List Members");
        System.out.println("7. Issue Book");
        System.out.println("8. Return Book");
        System.out.println("9. List Loans");
        System.out.println("0. Exit");
        System.out.print("Choose: ");
    }

    private static void addBook(LibraryService service) {
        System.out.print("Title: "); String title = scanner.nextLine();
        System.out.print("Author: "); String author = scanner.nextLine();
        System.out.print("Total copies: "); int total = Integer.parseInt(scanner.nextLine());
        String id = service.addBook(title, author, total);
        System.out.println("Added book with id: " + id);
    }

    private static void removeBook(LibraryService service) {
        System.out.print("Book ID: "); String id = scanner.nextLine();
        boolean ok = service.removeBook(id);
        System.out.println(ok ? "Book removed." : "Book not found.");
    }

    private static void listBooks(LibraryService service) {
        List<Book> books = service.listBooks();
        books.forEach(System.out::println);
    }

    private static void registerMember(LibraryService service) {
        System.out.print("Name: "); String name = scanner.nextLine();
        System.out.print("Email: "); String email = scanner.nextLine();
        String id = service.registerMember(name, email);
        System.out.println("Registered member with id: " + id);
    }

    private static void removeMember(LibraryService service) {
        System.out.print("Member ID: "); String id = scanner.nextLine();
        boolean ok = service.removeMember(id);
        System.out.println(ok ? "Member removed." : "Member not found.");
    }

    private static void listMembers(LibraryService service) {
        List<Member> members = service.listMembers();
        members.forEach(System.out::println);
    }

    private static void issueBook(LibraryService service) {
        System.out.print("Book ID: "); String bookId = scanner.nextLine();
        System.out.print("Member ID: "); String memberId = scanner.nextLine();
        String loanId = service.issueBook(bookId, memberId);
        System.out.println("Issued. Loan ID: " + loanId);
    }

    private static void returnBook(LibraryService service) {
        System.out.print("Loan ID: "); String loanId = scanner.nextLine();
        double fine = service.returnBook(loanId);
        System.out.println("Returned. Fine: " + fine);
    }

    private static void listLoans(LibraryService service) {
        List<Loan> loans = service.listLoans();
        loans.forEach(System.out::println);
    }
}
