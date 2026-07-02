package implementation.normal;

import model.IStack;

public class Stack implements IStack {

    private int[] array;

    private int count = 0;

    private static final int LENGTH = 1000;

    public Stack () {
        this.array = new int[LENGTH];
    }

    @Override
    public void add(int a) {
        if(this.count == this.LENGTH) throw new RuntimeException("The stack is full.");
        this.array[this.count] = a;
        this.count++;
    }

    @Override
    public void remove() {
        if(this.isEmpty()) throw new RuntimeException("The stack is empty");
        this.array[count - 1] = 0;
        this.count--;
    }

    @Override
    public boolean isEmpty() {
        return this.count == 0;
    }

    @Override
    public int getTop() {
        if(this.isEmpty()) throw new RuntimeException("The stack is empty");
        return this.array[this.count - 1];
    }

}
