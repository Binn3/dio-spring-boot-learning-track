package dio.budgeting;

import dio.budgeting.domain.Transaction;
import dio.budgeting.domain.Category;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TransactionTest {

    @Test
    void shouldRejectEmptyDescription() {
        assertThrows(IllegalArgumentException.class,
            () -> new Transaction("", 100, null));
    }

    @Test
    void shouldRejectNullDescription() {
        assertThrows(IllegalArgumentException.class,
            () -> new Transaction(null, 100, null));
    }

    @Test
    void shouldRejectZeroAmount() {
        assertThrows(IllegalArgumentException.class,
            () -> new Transaction("Test", 0, null));
    }

    @Test
    void shouldRejectNullCategory() {
        assertThrows(IllegalArgumentException.class,
            () -> new Transaction("Test", 100, null));
    }
}
