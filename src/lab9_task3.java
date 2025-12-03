class NotEnoughMoneyException extends Exception {
    public NotEnoughMoneyException(String message) {
        super(message);
    }
}

public class lab9_task3 {
    public static void main(String[] args) {
        Account myAccount = new Account("Emir", 500, "PL123456789");

        try {
            myAccount.transfer(800);
        } catch (NotEnoughMoneyException e) {
            System.out.println("Transfer failed: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Something else went wrong: " + e.getMessage());
        } finally {
            System.out.println("Current balance: " + myAccount.getBalance());
        }
    }
}


class Account {
    private String owner;
    private int balance;
    private String accountNumber;


    public Account(String owner, int balance, String accountNumber) {
        this.owner = owner;
        this.balance = balance;
        this.accountNumber = accountNumber;
    }


    public String getOwner() {
        return owner;
    }

    public int getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }


    public void setOwner(String owner) {
        this.owner = owner;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }


    public void transfer(int amount) throws NotEnoughMoneyException {
        if (amount > balance) {
            throw new NotEnoughMoneyException("Not enough money to transfer " + amount);
        }
        balance = balance - amount;
        System.out.println("Transfer successful! New balance: " + balance);
    }
}
