class BankAccount {
    private int balance;

    public BankAccount(int balance) {
        this.balance = balance;
    }

    // Синхронизированный депозит
    public synchronized void deposit(int amount) {
        balance += amount;
        System.out.println(Thread.currentThread().getName() +
                " внёс: " + amount + " | Новый баланс: " + balance);
    }

    // Синхронизированное снятие
    public synchronized void withdraw(int amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println(Thread.currentThread().getName() +
                    " снял: " + amount + " | Новый баланс: " + balance);
        } else {
            System.out.println(Thread.currentThread().getName() +
                    " попытка снять " + amount + " | Недостаточно средств!");
        }
    }
}

class DepositThread extends Thread {
    private BankAccount account;

    public DepositThread(BankAccount account) {
        this.account = account;
    }

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            account.deposit(100);
            try { Thread.sleep(100); } catch (Exception ignored) {}
        }
    }
}

class WithdrawThread extends Thread {
    private BankAccount account;

    public WithdrawThread(BankAccount account) {
        this.account = account;
    }

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            account.withdraw(70);
            try { Thread.sleep(120); } catch (Exception ignored) {}
        }
    }
}

public class thread7 {
    public static void main(String[] args) {

        BankAccount account = new BankAccount(200);

        Thread depositor = new DepositThread(account);
        Thread withdrawer = new WithdrawThread(account);

        depositor.setName("Депозит");
        withdrawer.setName("Снятие");

        depositor.start();
        withdrawer.start();
    }
}
