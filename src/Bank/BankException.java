package Bank;

public class BankException {
    public static class InsufficientAmt extends Exception{
        public InsufficientAmt(String msg){
            super(msg);
        }
    }

    public static class NegativeAmt extends Exception{
        public NegativeAmt(String msg){
            super(msg);
        }
    }
}
