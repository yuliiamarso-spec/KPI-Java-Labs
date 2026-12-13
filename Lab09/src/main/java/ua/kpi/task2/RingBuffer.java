package ua.kpi.task2;

import org.w3c.dom.Node;

public class RingBuffer {

    private static class Node{
        private String data;
        private Node next;
    }

    private Node tail;
    private Node head;
    private final int capacity;

    public RingBuffer(int capacity){
        if (capacity <= 0){
            throw new IllegalArgumentException("Неприпустима ємність");
        }

        this.capacity = capacity;

        Node firstNode = new Node();
        Node currentNode = firstNode;

        for (int i = 0; i < capacity; i++){
            Node nextNode = new Node();
            currentNode.next = nextNode;
            currentNode = currentNode.next ;
        }
        currentNode.next = firstNode;

        head = firstNode;
        tail = firstNode;
    }

    private boolean isEmpty(){
        return head == tail;
    }

    private boolean isFull(){
        return tail.next == head;
    }

    public synchronized void put(String message) throws InterruptedException{

        while (isFull()){
               wait();
        }

        tail.data = message;
        tail = tail.next;

        notifyAll();
    }

    public synchronized String take() throws InterruptedException{

        while (isEmpty()){
            wait();
        }

        String someMessage = head.data;
        head.data = null;
        head = head.next;
        notifyAll();

        return someMessage;
    }
}
