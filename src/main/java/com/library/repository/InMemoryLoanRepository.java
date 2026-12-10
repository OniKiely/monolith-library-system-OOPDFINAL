package main.java.com.library.repository;

import main.java.com.library.model.Loan;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class InMemoryLoanRepository implements LoanRepository {
    private final List<Loan> loans = new CopyOnWriteArrayList<>();
    public void save(Loan loan) { loans.add(loan); }
    public java.util.Optional<Loan> findActiveLoan(String itemId, String memberId) {
        return loans.stream().filter(l -> l.getItemId().equals(itemId) && l.getMemberId().equals(memberId) && !l.isReturned()).findFirst();
    }
    public List<Loan> findByMember(String memberId) {
        return new ArrayList<>(loans.stream().filter(l -> l.getMemberId().equals(memberId)).toList());
    }
    public List<Loan> findAll() { return new ArrayList<>(loans); }
}
