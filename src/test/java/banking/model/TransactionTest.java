//package banking.model;
//
//import model.Transaction;
//import org.junit.jupiter.api.DisplayName;
//import org.junit.jupiter.api.Test;
//
//import java.time.LocalDateTime;
//
//import static org.assertj.core.api.Assertions.assertThat;
//
//@DisplayName("Transactions")
//class TransactionTest {
//
//    @Test
//    void capturesFields() {
//        Transaction transaction = new Transaction(Transaction.Type.DEPOSIT, 250.00, 1250.00);
//
//        assertThat(transaction.getType()).isEqualTo(Transaction.Type.DEPOSIT);
//        assertThat(transaction.getAmount()).isEqualTo(250.00);
//        assertThat(transaction.getBalanceAfter()).isEqualTo(1250.00);
//        assertThat(transaction.getTimestamp()).isNotNull();
//    }
//
//    @Test
//    @DisplayName("timestamp is set to approximately now")
//    void timestampIsRecent() {
//        // ARRANGE
//        LocalDateTime before = LocalDateTime.now();
//
//        // ACT
//        Transaction transaction = new Transaction(Transaction.Type.WITHDRAWAL, 10.0, 90.0);
//        LocalDateTime after = LocalDateTime.now();
//
//        // ASSERT
//        assertThat(transaction.getTimestamp())
//                .isAfterOrEqualTo(before)
//                .isBeforeOrEqualTo(after);
//    }
//
//    @Test
//    @DisplayName("all transaction types can be recorded")
//    void allTypesAreSupported() {
//        assertThat(new Transaction(Transaction.Type.DEPOSIT, 1.0, 1.0).getType())
//                .isEqualTo(Transaction.Type.DEPOSIT);
//        assertThat(new Transaction(Transaction.Type.WITHDRAWAL, 1.0, 1.0).getType())
//                .isEqualTo(Transaction.Type.WITHDRAWAL);
//        assertThat(new Transaction(Transaction.Type.TRANSFER, 1.0, 1.0).getType())
//                .isEqualTo(Transaction.Type.TRANSFER);
//    }
//}
