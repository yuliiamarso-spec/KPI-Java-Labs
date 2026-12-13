package ua.kpi.task2;

import ua.kpi.task1.Account;

import java.util.ArrayList;
import java.util.FormatFlagsConversionMismatchException;
import java.util.concurrent.ThreadLocalRandom;

public class ProducerConsumerTask {
    private static final int PRODUCER_COUNT = 5;
    private static final int TRANSFER_COUNT = 2;
    private static final int MESSAGE_COUNT = 100;
    private static final int BUFFER_CAPACITY = 10;

    public void run(){
        RingBuffer firstBuffer = new RingBuffer(BUFFER_CAPACITY);
        RingBuffer secondBuffer = new RingBuffer(BUFFER_CAPACITY);


        for (int i = 0; i < PRODUCER_COUNT; i++){
            Producer producer = new Producer(i + 1, firstBuffer);
            Thread thread = new Thread(producer);

            thread.setDaemon(true);
            thread.start();
        }

        for (int i = 0; i < TRANSFER_COUNT; i++){
            Transfer transfer = new Transfer(PRODUCER_COUNT + i + 1, firstBuffer, secondBuffer);
            Thread thread = new Thread(transfer);

            thread.setDaemon(true);
            thread.start();
        }

        try {
            for (int i = 0; i < MESSAGE_COUNT; i++) {
                String consoleMessage = secondBuffer.take();
                System.out.println(consoleMessage);
            }
        }
        catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
