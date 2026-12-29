package dio.budgeting.domain;

import lombok.Getter;

@Getter
public class Transaction {

    private TransactionId id;
    private String description;
    private long amount;
    private Category category;

    public Transaction(TransactionId id, String description,
                       long amount, Category category) {

        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException(
                "Description cannot be empty.");
        }

        if (amount == 0) {
            throw new IllegalArgumentException(
                "Transaction amount cannot be zero.");
        }

        if (category == null) {
            throw new IllegalArgumentException(
                "Category is required.");
        }

        this.id = id;
        this.description = description;
        this.amount = amount;
        this.category = category;
    }

    public Transaction(String description, long amount,
                       Category category) {
        this(new TransactionId(), description, amount, category);
    }
}
