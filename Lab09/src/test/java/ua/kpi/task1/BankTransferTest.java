package ua.kpi.task1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BankTransferTest {

    private Account first;
    private Account second;
    private Bank bank;

    @BeforeEach
    void setUp() {
        first = new Account(1, 1000);
        second = new Account(2, 500);

        bank = new Bank(List.of(first, second));
    }

    @Test
    void testSuccessfulTransfer() {
        bank.transfer(first, second, 300);

        assertEquals(700, first.getBalance());
        assertEquals(800, second.getBalance());
    }

    @Test
    void testInsufficientFunds() {
        bank.transfer(first, second, 1500);

        assertEquals(1000, first.getBalance());
        assertEquals(500, second.getBalance());
    }

    @Test
    void testFullBalanceTransfer() {
        bank.transfer(first, second, 1000);

        assertEquals(0, first.getBalance());
        assertEquals(1500, second.getBalance());
    }

    @Test
    void testZeroAmount() {
        bank.transfer(first, second, 0);

        assertEquals(1000, first.getBalance());
        assertEquals(500, second.getBalance());
    }

    @Test
    void testNegativeAmount() {
        bank.transfer(first, second, -200);

        assertEquals(1000, first.getBalance());
        assertEquals(500, second.getBalance());
    }

    @Test
    void testSameAccount() {
        bank.transfer(first, first, 300);

        assertEquals(1000, first.getBalance());
        assertEquals(500, second.getBalance());
    }
}