package ua.kpi.task2;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

@Timeout(5)
public class RingBufferTest {

    @Test
    void testPutAndTake() throws InterruptedException {
        RingBuffer buffer = new RingBuffer(3);

        buffer.put("Повідомлення 1");

        assertEquals("Повідомлення 1", buffer.take());
    }

    @Test
    void testFIFO() throws InterruptedException {
        RingBuffer buffer = new RingBuffer(3);

        buffer.put("A");
        buffer.put("B");
        buffer.put("C");

        assertEquals("A", buffer.take());
        assertEquals("B", buffer.take());
        assertEquals("C", buffer.take());
    }

    @Test
    void testCircularBuffer() throws InterruptedException {
        RingBuffer buffer = new RingBuffer(2);

        buffer.put("A");
        buffer.put("B");

        assertEquals("A", buffer.take());

        buffer.put("C");

        assertEquals("B", buffer.take());

        buffer.put("D");

        assertEquals("C", buffer.take());
        assertEquals("D", buffer.take());
    }

    @Test
    void testInvalidCapacity() {
        assertThrows(IllegalArgumentException.class,
                () -> new RingBuffer(0));

        assertThrows(IllegalArgumentException.class,
                () -> new RingBuffer(-1));
    }

    @Test
    void testEmptyBuffer() throws Exception {
        RingBuffer buffer = new RingBuffer(1);

        FutureTask<String> task = new FutureTask<>(buffer::take);

        Thread consumer = new Thread(task);
        consumer.setDaemon(true);
        consumer.start();

        try {
            waitForWaitingState(consumer);

            assertFalse(task.isDone());

            buffer.put("A");

            assertEquals("A", task.get(2, TimeUnit.SECONDS));
        } finally {
            consumer.interrupt();
        }
    }

    @Test
    void testFullBuffer() throws Exception {
        RingBuffer buffer = new RingBuffer(1);

        buffer.put("A");

        FutureTask<Void> task = new FutureTask<>(() -> {
            buffer.put("B");
            return null;
        });

        Thread producer = new Thread(task);
        producer.setDaemon(true);
        producer.start();

        try {
            waitForWaitingState(producer);

            assertFalse(task.isDone());

            assertEquals("A", buffer.take());

            task.get(2, TimeUnit.SECONDS);

            assertEquals("B", buffer.take());
        } finally {
            producer.interrupt();
        }
    }

    private void waitForWaitingState(Thread thread)
            throws InterruptedException {

        long deadline = System.nanoTime()
                + TimeUnit.SECONDS.toNanos(2);

        while (thread.getState() != Thread.State.WAITING
                && System.nanoTime() < deadline) {
            Thread.sleep(1);
        }

        assertEquals(Thread.State.WAITING, thread.getState());
    }
}