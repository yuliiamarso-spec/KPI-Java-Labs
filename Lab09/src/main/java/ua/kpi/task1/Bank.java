package ua.kpi.task1;

import java.util.List;

public class Bank {
    private final List<Account> accounts;

    public Bank(List<Account> accounts){
        this.accounts = accounts;
    }

    public void transfer(Account from, Account to, int amount){
        if (from == to) {
            System.out.println("Рахунки відправника та отримувача повинні бути різними");
            return;
        }

        if (amount <= 0) {
            System.out.println("Сума переказу повинна бути більшою за нуль");
            return;
        }

        Account firstAccount;
        Account secondAccount;

        if (from.getId() < to.getId()) {
            firstAccount = from;
            secondAccount = to;
        } else {
            firstAccount = to;
            secondAccount = from;
        }

        synchronized (firstAccount) {
            synchronized (secondAccount) {
                if (from.withdraw(amount)) {
                    to.deposit(amount);
                }
            }
        }
    }

    public long getTotalBalance(){
        long totalBalance = 0;
        for(Account account : accounts){
            totalBalance += account.getBalance();
        }
        return totalBalance;
    }

    public List<Account> getAccounts(){
        return accounts;
    }
}
