public class BankAccount {
    String owner;
    int balance;

    BankAccount(String owner,int balance) {
        this.owner = owner;
        this.balance = balance;
    }
    String getOwner() {
        return this.owner;
    }
    int getBalance() {
        return this.balance;
    }
    void setOwner(String newOwner) {
        this.owner = newOwner;
    }
    void deposit(int amount) {
        this.balance += amount;
    }
    void withdraw(int amount) {
        this.balance -= amount;
    }
    void printBalance() {
        System.out.println("Balance is " + this.balance);
    }
}
