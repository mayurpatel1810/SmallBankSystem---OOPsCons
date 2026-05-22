package Bank;

public class BankSystem implements BankBalanceSystem {

    String name;
    int AccId;
    String AccType;
    double balance;

    public BankSystem(int accId, String name, String accType, double bal) throws BankException.InsufficientAmt {
        if (accType.equalsIgnoreCase("Savings") && bal < 1000){
            throw new BankException.InsufficientAmt("Bank Balance in saving account is less than 1000");
        }
        if (accType.equalsIgnoreCase("Current") && bal < 5000){
            throw new BankException.InsufficientAmt("Bank Balance in current account is less than 5000");
        }
        AccId = accId;
        this.name = name;
        AccType = accType;
        this.balance = bal;
    }

    @Override
    public void deposit(double amt) throws BankException.NegativeAmt {
        if(amt < 0){
            throw new BankException.NegativeAmt("Amount entered is Negative");
        }
        balance+=amt;

        System.out.println(balance + "Rs. Amount is Deposited in Account Successfully");
    }

    @Override
    public void withdrawal(double amt) throws Exception{
        if(amt < 0){
            throw new BankException.NegativeAmt("Amount entered is Negative");
        }
        if (AccType.equalsIgnoreCase("Savings") && balance - amt < 1000){
            throw new BankException.InsufficientAmt("Bank Balance in saving account is less than 1000");
        }
        if (AccType.equalsIgnoreCase("Current") && balance - amt < 5000){
            throw new BankException.InsufficientAmt("Bank Balance in current account is less than 5000");
        }

        balance-=amt;

        System.out.println(balance + "Rs. Amount is Withdrawal from your Account Successfully");
    }

    @Override
    public void checkBalance() throws BankException.InsufficientAmt {
        if (AccType.equalsIgnoreCase("Savings") && balance < 1000){
            throw new BankException.InsufficientAmt("Bank Balance in saving account is less than 1000");
        }
        if (AccType.equalsIgnoreCase("Current") && balance < 5000){
            throw new BankException.InsufficientAmt("Bank Balance in current account is less than 5000");
        }

        System.out.println("Your Current Bank Account Amount is " + balance);
    }

    @Override
    public void balanceInquire() {
        double reAmt = 0;
        if (AccType.equalsIgnoreCase("Savings") && balance < 1000){
            System.out.println("What is the number of Amount required to fulfill constraint for Saving Account");
            reAmt = 1000 - balance;
            System.out.println("You have to pay "+reAmt+" in your saving account");
        }
        if (AccType.equalsIgnoreCase("Current") && balance < 5000){
            System.out.println("What is the number of Amount required to fulfill constraint for Current Account");
            reAmt = 5000 - balance;
            System.out.println("You have to pay "+reAmt+" in your Current account");
        }
    }

    @Override
    public void notification() {
        if (AccType.equalsIgnoreCase("Savings") && balance < 1000){
            System.out.println("There is very less Amount in your Saving Bank Balance i.e. 1000");
        }
        if (AccType.equalsIgnoreCase("Current") && balance < 5000){
            System.out.println("There is very less Amount in your Current Bank Balance i.e. 5000");
        }

        System.out.println("Have Best Wishes! Thank You!");
    }
}
