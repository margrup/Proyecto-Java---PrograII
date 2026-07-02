package Ejercicio2;

public class StackGeneric<T> implements IStackGeneric<T> {

    private T[] array;

    private int count = 0;

    private static final int LENGTH = 1000;

    public StackGeneric() {
        this.array = (T[]) new Object[LENGTH];
    }

    @Override
    public void add (T a){
        if (this.count == this.LENGTH) throw new RuntimeException("The stack is full.");
        this.array[this.count] = a;
        this.count++;
    }

    @Override
    public void remove () {
        if (this.isEmpty()) throw new RuntimeException("The stack is empty");
        this.array[count - 1] = null;
        this.count--;
    }

    @Override
    public boolean isEmpty () {
        return this.count == 0;
    }

    @Override
    public T getTop() {
        if (this.isEmpty()) throw new RuntimeException("The stack is empty");
        return this.array[this.count - 1];
    }
}
