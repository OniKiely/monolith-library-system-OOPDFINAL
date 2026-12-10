package main.java.com.library.ui;

import main.java.com.library.command.BorrowBookCommand;
import main.java.com.library.command.CommandInvoker;
import main.java.com.library.command.ReserveBookCommand;
import main.java.com.library.command.ReturnBookCommand;
import main.java.com.library.exception.LibraryException;
import main.java.com.library.factory.BookCreator;
import main.java.com.library.factory.DvdCreator;
import main.java.com.library.factory.JournalCreator;
import main.java.com.library.model.LibraryItem;
import main.java.com.library.model.Loan;
import main.java.com.library.model.Member;
import main.java.com.library.model.MemberType;
import main.java.com.library.repository.InMemoryLibraryItemRepository;
import main.java.com.library.repository.InMemoryLoanRepository;
import main.java.com.library.repository.InMemoryMemberRepository;
import main.java.com.library.service.LibraryService;

import java.time.LocalDate;
import java.util.Scanner;

public class TerminalApplication {
    private final Scanner scanner;
    private final LibraryService service;
    private final CommandInvoker invoker = new CommandInvoker();

    public TerminalApplication() {
        scanner = new Scanner(System.in);
        service = new LibraryService(new InMemoryLibraryItemRepository(), new InMemoryMemberRepository(), new InMemoryLoanRepository());
        seedData();
    }

    public void run() {
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> search();
                    case "2" -> addItem();
                    case "3" -> borrow();
                    case "4" -> returnItem();
                    case "5" -> reserve();
                    case "6" -> viewMemberLoans();
                    case "7" -> viewAllLoans();
                    case "0" -> running = false;
                    default -> System.out.println("Please choose a valid option.");
                }
            } catch (LibraryException | IllegalArgumentException | IllegalStateException ex) {
                System.out.println("Operation failed: " + ex.getMessage());
            }
        }
        scanner.close();
        System.out.println("Goodbye.");
    }

    private void printMenu() {
        System.out.println("\n=== Library Management System ===");
        System.out.println("1. Search books/items");
        System.out.println("2. Add library item");
        System.out.println("3. Borrow item");
        System.out.println("4. Return item");
        System.out.println("5. Reserve item");
        System.out.println("6. View a member's loans");
        System.out.println("7. View all loans");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }

    private void search() {
        System.out.print("Title search: ");
        service.search(scanner.nextLine()).forEach(System.out::println);
    }

    private void addItem() {
        System.out.print("Type (book/dvd/journal): ");
        String type = scanner.nextLine().trim().toLowerCase();
        System.out.print("Id: "); String id = scanner.nextLine();
        System.out.print("Title: "); String title = scanner.nextLine();
        System.out.print(type.equals("book") ? "Author: " : type.equals("dvd") ? "Duration in minutes: " : "Issue number: ");
        String detail = scanner.nextLine();
        LibraryItem item = switch (type) {
            case "book" -> new BookCreator().create(id, title, detail);
            case "dvd" -> new DvdCreator().create(id, title, detail);
            case "journal" -> new JournalCreator().create(id, title, detail);
            default -> throw new IllegalArgumentException("Unknown item type.");
        };
        service.addItem(item);
        System.out.println("Item added.");
    }

    private void borrow() {
        System.out.print("Item id: "); String itemId = scanner.nextLine();
        System.out.print("Member id: "); String memberId = scanner.nextLine();
        BorrowBookCommand command = new BorrowBookCommand(service, itemId, memberId);
        invoker.run(command);
        System.out.println("Item borrowed. Due date: " + command.getLoan().getDueOn());
    }

    private void returnItem() {
        System.out.print("Item id: "); String itemId = scanner.nextLine();
        System.out.print("Member id: "); String memberId = scanner.nextLine();
        ReturnBookCommand command = new ReturnBookCommand(service, itemId, memberId, LocalDate.now());
        invoker.run(command);
        System.out.println("Item returned. Late fee: $" + command.getFee());
    }

    private void reserve() {
        System.out.print("Item id: "); String itemId = scanner.nextLine();
        System.out.print("Member id: "); String memberId = scanner.nextLine();
        invoker.run(new ReserveBookCommand(service, itemId, memberId));
        System.out.println("Reservation registered.");
    }

    private void viewMemberLoans() {
        System.out.print("Member id: ");
        String memberId = scanner.nextLine();
        printLoans(service.getLoansForMember(memberId));
    }

    private void viewAllLoans() {
        printLoans(service.getAllLoans());
    }

    private void printLoans(java.util.List<Loan> loans) {
        if (loans.isEmpty()) {
            System.out.println("No loans found.");
            return;
        }
        System.out.println("\nLoan history:");
        loans.forEach(loan -> System.out.println(
                "Item: " + loan.getItemId()
                        + " | Member: " + loan.getMemberId()
                        + " | Borrowed: " + loan.getBorrowedOn()
                        + " | Due: " + loan.getDueOn()
                        + " | Status: " + (loan.isReturned() ? "Returned on " + loan.getReturnedOn() : "Active")));
    }

    private void seedData() {
        service.addMember(new Member("M001", "Alex", MemberType.STANDARD));
        service.addMember(new Member("M002", "Jordan", MemberType.PREMIUM));
        service.addItem(new BookCreator().create("B001", "Clean Code", "Robert C. Martin"));
        service.addItem(new DvdCreator().create("D001", "The Matrix", "136"));
        service.addItem(new JournalCreator().create("J001", "Science Weekly", "42"));
    }
}
