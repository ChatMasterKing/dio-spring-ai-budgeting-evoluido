package dio.budgeting.application;

import dio.budgeting.domain.Category;
import dio.budgeting.domain.Transaction;
import dio.budgeting.domain.TransactionRepository;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class CalculateTotalByCategoryUseCaseTest {

    @Test
    void should_calculateTotalByCategory() {
        var repository = new InMemoryTransactionRepository(List.of(
                new Transaction("Mercado", 8050, Category.GROCERIES),
                new Transaction("Padaria", 1250, Category.GROCERIES)
        ));
        var useCase = new CalculateTotalByCategoryUseCase(repository);

        var output = useCase.execute(Category.GROCERIES);

        assertThat(output.category()).isEqualTo("GROCERIES");
        assertThat(output.transactionCount()).isEqualTo(2);
        assertThat(output.totalAmount()).isEqualTo(93.0);
    }

    private record InMemoryTransactionRepository(List<Transaction> transactions) implements TransactionRepository {
        @Override
        public Transaction save(Transaction transaction) {
            return transaction;
        }

        @Override
        public List<Transaction> findAllByCategory(Category category) {
            return transactions.stream()
                    .filter(transaction -> transaction.getCategory() == category)
                    .toList();
        }
    }
}
