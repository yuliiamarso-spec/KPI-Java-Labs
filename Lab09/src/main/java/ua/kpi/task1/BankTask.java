package ua.kpi.task1;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadLocalRandom;

public class BankTask {
    static final int ACCOUNT_COUNT = 100;
    static final int THREAD_COUNT = 3000;
    List<Account> accounts;


    public List<Account> createAccounts(){
        ArrayList<Account> accounts = new ArrayList<>();

        ThreadLocalRandom random = ThreadLocalRandom.current();

        for (int i = 0; i < ACCOUNT_COUNT; i++) {
            int id = i + 1;
            int balance = random.nextInt(1000, 10001);

            Account account = new Account(id, balance);
            accounts.add(account);
        }

        return accounts;
    }

    public void executeTransfers(Bank bank){
        List<Account> accounts = bank.getAccounts();


        ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor();

        for (int i = 0; i < THREAD_COUNT; i++) {
            executor.submit(() -> {
                ThreadLocalRandom random = ThreadLocalRandom.current();

                Account from = accounts.get(random.nextInt(accounts.size()));
                Account to = accounts.get(random.nextInt(accounts.size()));

                while (from == to) {
                    to = accounts.get(random.nextInt(accounts.size()));
                }

                int amount = random.nextInt(1, 1001);

                bank.transfer(from, to, amount);
            });
        }
        executor.close();
    }

    public void run(){
        List<Account> accounts = createAccounts();
        Bank bank = new Bank(accounts);

        long initialTotalBalance = bank.getTotalBalance();

        executeTransfers(bank);

        long finalTotalBalance = bank.getTotalBalance();

        System.out.println("Кількість банківських рахунків: " + ACCOUNT_COUNT);
        System.out.println("Кількість потоків: " + THREAD_COUNT);

        System.out.println("Загальна сума коштів до переказів: " + initialTotalBalance);
        System.out.println("Загальна сума коштів після переказів: " + finalTotalBalance);

        if (initialTotalBalance == finalTotalBalance) {
            System.out.println("Загальна сума коштів у банку залишилася незмінною.");
        } else {
            System.out.println("Помилка! Загальна сума коштів у банку змінилася.");
        }

        boolean hasNegativeBalance = false;

        for (Account account : accounts) {
            if (account.getBalance() < 0) {
                hasNegativeBalance = true;
                break;
            }
        }

        if (hasNegativeBalance) {
            System.out.println("Помилка! Виявлено рахунки з від'ємним балансом.");
        } else {
            System.out.println("Рахунки з від'ємним балансом відсутні.");
        }
    }
}
