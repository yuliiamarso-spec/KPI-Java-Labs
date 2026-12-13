package ua.kpi.task2;

public class Transfer implements Runnable{
    private final int id;
    private final RingBuffer firstBuffer;
    private final RingBuffer secondBuffer;

    public Transfer(int id, RingBuffer firstBuffer, RingBuffer secondBuffer){
        this.id = id;
        this.firstBuffer = firstBuffer;
        this.secondBuffer = secondBuffer;
    }

    @Override
    public void run() {
        while (true){

            try {
                String acceptedMessage = firstBuffer.take();
                String newMessage = "Потік № " + id + " переклав  повідомлення " + acceptedMessage;
                secondBuffer.put(newMessage);
            }
            catch (InterruptedException e){
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
