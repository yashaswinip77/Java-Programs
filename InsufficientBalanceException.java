class InsufficientBalanceException extends Exception {
    InsufficientBalanceException(String msg) {
        super(msg);
    }
}

class SavingsVault {
    double balance = 5000;

    void withdraw(double amount) throws InsufficientBalanceException {
        if (amount > balance) {
            throw new InsufficientBalanceException("Withdrawal amount is greater than balance");
        } else {
            balance = balance - amount;
            System.out.println("Withdrawal successful");
            System.out.println("Remaining balance: " + balance);
        }
    }
}

public class AccountWithdrawCheck {
    public static void main(String[] args) {
        SavingsVault b = new SavingsVault();
        try {
            b.withdraw(2000);
        } catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }
    }
}

/*
================ OUTPUT ================
Withdrawal successful
Remaining balance: 3000.0
========================================
*/
