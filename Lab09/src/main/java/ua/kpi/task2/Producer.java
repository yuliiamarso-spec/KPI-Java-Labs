package ua.kpi.task2;

public class Producer implements Runnable {
    private final int id;
    private final RingBuffer buffer;

    public Producer(int id, RingBuffer buffer){
        this.id = id;
        this.buffer = buffer;
    }

    @Override
    public void run() {
        int messageCount = 1;

        while (true){
            String message = "Потік № " + id + " згенерував повідомлення " + messageCount;

            try {
                buffer.put(message);
            }
            catch (InterruptedException e){
                Thread.currentThread().interrupt();
                return;
            }
            messageCount++;
        }
    }
}
