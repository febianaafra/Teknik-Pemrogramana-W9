package com.p2p;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;
import com.p2p.domain.*;
import com.p2p.service.*;

public class LoanServiceTest {

    @Test
    void shouldRejectLoanWhenBorrowerNotVerified() {
        Borrower borrower = new Borrower(false, 700);
        LoanService service = new LoanService();
        assertThrows(IllegalArgumentException.class, () -> {
            service.createLoan(borrower, BigDecimal.valueOf(1000));
        });
    }

    @Test
    void shouldRejectLoanWhenAmountIsZeroOrNegative() {
        Borrower borrower = new Borrower(true, 700);
        LoanService service = new LoanService();
        assertThrows(IllegalArgumentException.class, () -> {
            service.createLoan(borrower, BigDecimal.valueOf(0));
        });
    }

    @Test
    void shouldApproveLoanWhenCreditScoreHigh() {
        Borrower borrower = new Borrower(true, 700);
        LoanService service = new LoanService();
        Loan loan = service.createLoan(borrower, BigDecimal.valueOf(1000));
        assertEquals(Loan.Status.APPROVED, loan.getStatus());
    }

    @Test
    void shouldRejectLoanWhenCreditScoreLow() {
        Borrower borrower = new Borrower(true, 500);
        LoanService service = new LoanService();
        Loan loan = service.createLoan(borrower, BigDecimal.valueOf(1000));
        assertEquals(Loan.Status.REJECTED, loan.getStatus());
    }
}
