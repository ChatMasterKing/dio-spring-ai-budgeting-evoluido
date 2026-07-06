package dio.budgeting.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class TransactionTest {

    @Test
    void should_createTransaction_when_dataIsValid() {
        var transaction = new Transaction("Compra no mercado", 8050, Category.GROCERIES);

        assertThat(transaction.getDescription()).isEqualTo("Compra no mercado");
        assertThat(transaction.getAmount()).isEqualTo(8050);
        assertThat(transaction.getCategory()).isEqualTo(Category.GROCERIES);
    }

    @Test
    void should_throwException_when_amountIsInvalid() {
        assertThatThrownBy(() -> new Transaction("Compra no mercado", 0, Category.GROCERIES))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("O valor da transação deve ser maior que zero.");
    }

    @Test
    void should_throwException_when_descriptionIsBlank() {
        assertThatThrownBy(() -> new Transaction(" ", 8050, Category.GROCERIES))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("A descrição da transação é obrigatória.");
    }
}
