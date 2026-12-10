package main.java.com.library.service;

import main.java.com.library.exception.ItemNotAvailableException;
import main.java.com.library.exception.ItemNotFoundException;
import main.java.com.library.exception.LoanNotFoundException;
import main.java.com.library.exception.MemberNotFoundException;
import main.java.com.library.model.LibraryItem;
import main.java.com.library.model.Loan;
import main.java.com.library.model.Member;
import main.java.com.library.model.MemberType;
import main.java.com.library.observer.BookAvailabilitySubject;
import main.java.com.library.observer.MemberNotificationObserver;
import main.java.com.library.repository.LibraryItemRepository;
import main.java.com.library.repository.LoanRepository;
import main.java.com.library.repository.MemberRepository;
import main.java.com.library.singleton.AppConfig;
import main.java.com.library.strategy.LateFeeCalculator;
import main.java.com.library.strategy.PremiumLateFeeStrategy;
import main.java.com.library.strategy.StandardLateFeeStrategy;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.Map;

public class LibraryService {
    private final LibraryItemRepository itemRepository;
    private final MemberRepository memberRepository;
    private final LoanRepository loanRepository;
    private final Map<String, BookAvailabilitySubject> availabilitySubjects = new HashMap<>();

    public LibraryService(LibraryItemRepository itemRepository, MemberRepository memberRepository, LoanRepository loanRepository) {
        this.itemRepository = itemRepository;
        this.memberRepository = memberRepository;
        this.loanRepository = loanRepository;
    }

    public void addItem(LibraryItem item) { itemRepository.save(item); }
    public void addMember(Member member) { memberRepository.save(member); }
    public java.util.List<LibraryItem> search(String title) { return itemRepository.findByTitle(title); }
    public java.util.List<Loan> getLoansForMember(String memberId) {
        getMember(memberId);
        return loanRepository.findByMember(memberId);
    }
    public java.util.List<Loan> getAllLoans() { return loanRepository.findAll(); }
    public java.util.Optional<Loan> getActiveLoan(String itemId, String memberId) {
        return loanRepository.findActiveLoan(itemId, memberId);
    }

    public Loan borrow(String itemId, String memberId) {
        LibraryItem item = getItem(itemId);
        getMember(memberId);
        if (!item.isAvailable()) throw new ItemNotAvailableException(item.getTitle());
        item.setAvailable(false);
        LocalDate borrowedOn = LocalDate.now();
        Loan loan = new Loan(itemId, memberId, borrowedOn, borrowedOn.plusDays(AppConfig.getInstance().getLoanPeriodDays()));
        loanRepository.save(loan);
        return loan;
    }

    public BigDecimal returnItem(String itemId, String memberId, LocalDate returnDate) {
        LibraryItem item = getItem(itemId);
        Member member = getMember(memberId);
        Loan loan = loanRepository.findActiveLoan(itemId, memberId).orElseThrow(() -> new LoanNotFoundException(itemId, memberId));
        loan.markReturned(returnDate);
        item.setAvailable(true);
        notifyWaitingMembers(item);
        int overdueDays = (int) Math.max(0, ChronoUnit.DAYS.between(loan.getDueOn(), returnDate));
        LateFeeCalculator calculator = new LateFeeCalculator(member.getType() == MemberType.PREMIUM ? new PremiumLateFeeStrategy() : new StandardLateFeeStrategy());
        return calculator.calculate(overdueDays);
    }

    public void reserve(String itemId, String memberId) {
        LibraryItem item = getItem(itemId);
        Member member = getMember(memberId);
        if (item.isAvailable()) throw new IllegalStateException("Available items do not need a reservation.");
        availabilitySubjects.computeIfAbsent(itemId, ignored -> new BookAvailabilitySubject())
                .subscribe(new MemberNotificationObserver(member));
    }

    public void subscribeToAvailability(String itemId, Member member, MemberNotificationObserver observer) {
        getItem(itemId);
        availabilitySubjects.computeIfAbsent(itemId, ignored -> new BookAvailabilitySubject()).subscribe(observer);
    }

    private void notifyWaitingMembers(LibraryItem item) {
        BookAvailabilitySubject subject = availabilitySubjects.get(item.getId());
        if (subject != null) subject.notifyAvailable(item);
    }

    private LibraryItem getItem(String id) { return itemRepository.findById(id).orElseThrow(() -> new ItemNotFoundException(id)); }
    private Member getMember(String id) { return memberRepository.findById(id).orElseThrow(() -> new MemberNotFoundException(id)); }
}
