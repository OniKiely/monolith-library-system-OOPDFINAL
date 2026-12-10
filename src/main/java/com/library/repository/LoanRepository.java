package main.java.com.library.repository;

import main.java.com.library.model.Loan;
import java.util.List;
import java.util.Optional;

public interface LoanRepository {
    void save(Loan loan);
    Optional<Loan> findActiveLoan(String itemId, String memberId);
    List<Loan> findByMember(String memberId);
    List<Loan> findAll();
}
