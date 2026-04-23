import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;
public class LoanServiceTest {
        @Test
    void shouldRejectLoanWhenBorrowerNotVerified() {

        Borrower borrower = new Borrower(false, 700);
        LoanService service = new LoanService();

        assertThrows(IllegalArgumentException.class, () -> {
            service.createLoan(borrower, BigDecimal.valueOf(1000));
        });
}

        assertTrue(true);
        }
}