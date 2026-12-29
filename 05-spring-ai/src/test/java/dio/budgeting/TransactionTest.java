package dio.budgeting;

import dio.budgeting.domain.Transaction;
import dio.budgeting.domain.Category;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TransactionTest {

    @Test
    void shouldCreateValidTransaction() {
        Transaction transaction = new Transaction(
            "Supermarket", 100, Category.GROCERIES);

        assertNotNull(transaction.getId());
        assertEquals("Supermarket", transaction.getDescription());
        assertEquals(100L, transaction.getAmount());
        assertEquals(Category.GROCERIES, transaction.getCategory());
    }

    @Test
    void shouldRejectEmptyDescription() {
        assertThrows(IllegalArgumentException.class,
            () -> new Transaction("", 100, Category.GROCERIES));
    }

    @Test
    void shouldRejectNullDescription() {
        assertThrows(IllegalArgumentException.class,
            () -> new Transaction(null, 100, Category.GROCERIES));
    }

    @Test
    void shouldRejectBlankDescription() {
        assertThrows(IllegalArgumentException.class,
            () -> new Transaction("   ", 100, Category.GROCERIES));
    }

    @Test
    void shouldRejectZeroAmount() {
        assertThrows(IllegalArgumentException.class,
            () -> new Transaction("Test", 0, Category.PHARMA));
    }

    @Test
    void shouldRejectNullCategory() {
        assertThrows(IllegalArgumentException.class,
            () -> new Transaction("Test", 100, null));
    }

    @Test
    void shouldAcceptNegativeAmount() {
        Transaction transaction = new Transaction(
            "Fuel", -100, Category.AUTO);

        assertEquals(-100L, transaction.getAmount());
    }
}
