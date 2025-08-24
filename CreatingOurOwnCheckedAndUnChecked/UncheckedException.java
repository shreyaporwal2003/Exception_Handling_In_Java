package CreatingOurOwnCheckedAndUnChecked;

class NegativeBalanceException extends RuntimeException{
    public NegativeBalanceException(String message){
        super(message);

    }
}

public class UncheckedException {

    public static void withdraw(int amount,int balance){
        if(amount>balance){
            throw  new NegativeBalanceException("InSufficient Balance");
        }
        System.out.println("Amount Withdraw");
    }
    public static void main(String[] args) {

        withdraw(4000, 5000);

        
    }
}
