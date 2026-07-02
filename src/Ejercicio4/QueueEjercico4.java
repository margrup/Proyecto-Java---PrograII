package Ejercicio4;

import model.IQueue;

public class QueueEjercico4 implements IQueue {

    private final int[] array;
    private int count;
    private static final int LENGTH = 1000;

    public QueueEjercico4() {
        this.array = new int[LENGTH];
        this.count = 0;
    }

    public QueueEjercico4(int... elements) {
        this.array = new int[LENGTH];
        this.count = 0;
        for (int element : elements) {
            this.add(element);
        }
    }

    @Override
    public void add(int a) {
        if(this.count == this.LENGTH) throw new RuntimeException("The queue is full.");
        this.array[this.count] = a;
        this.count++;
    }

    @Override
    public void remove() {
        if(this.isEmpty()) throw new RuntimeException("The queue is empty");

        for (int i = 0; i < this.array.length - 1; i++) {
            this.array[i] = this.array[i + 1];
        }
        this.count--;
    }

    @Override
    public boolean isEmpty() {
        return this.count == 0;
    }

    @Override
    public int getFirst() {
        if(this.isEmpty()) throw new RuntimeException("The queue is empty");
        return this.array[0];
    }

}
