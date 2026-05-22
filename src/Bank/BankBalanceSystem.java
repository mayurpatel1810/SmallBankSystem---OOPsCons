package Bank;

public interface BankBalanceSystem {
    void deposit(double amt) throws BankException.NegativeAmt;

    void withdrawal(double amt) throws Exception;

    void checkBalance() throws BankException.InsufficientAmt;

    void balanceInquire();

    void notification();
}
