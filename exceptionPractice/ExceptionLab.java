import java.io.IOException;
import java.math.BigDecimal;

public class ExceptionLab {

    public static void checkedExperiment() throws IOException {
        throw new IOException("Unable to read file");
    }

    public static void bankAccountCheck(BankAccount bankAccount, BigDecimal amount) {
        try {
            bankAccount.withdraw(amount);

        } catch (InsufficientFundsException | InvalidAmountException ex) {
            System.out.println(ex.getMessage());
        }
        System.out.println(bankAccount.getBalance());
    }

    public static void main(String[] args) {
        BankAccount bankAccount = new BankAccount(BigDecimal.valueOf(100));
        bankAccountCheck(bankAccount, BigDecimal.valueOf(30));
        bankAccountCheck(bankAccount, BigDecimal.valueOf(-20));
        bankAccountCheck(bankAccount, BigDecimal.valueOf(200));
        bankAccountCheck(bankAccount, BigDecimal.valueOf(0));
        bankAccountCheck(bankAccount, null);
        bankAccountCheck(bankAccount, BigDecimal.valueOf(70));
    }

}
