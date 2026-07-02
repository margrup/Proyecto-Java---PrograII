package Ejercicio1;

import Utils.StackUtils;
import model.IStack;

public class QueueOS implements QueueOfStacks{
    private final int MAX;
    private final IStack[] array;
    private int count;

    public QueueOS(int n) {
        array = new IStack[n];
        MAX = n;
        count = 0;
    }

    @Override
    public void add(IStack stack) {
        if (count > MAX) {
            throw new RuntimeException("No se puede agregar el elemento, ya que se ");
        }

        int a = StackUtils.size(stack);
        if (a != MAX) {
            return;
        }

        array[count] = stack;
        count++;
    }

    @Override
    public void remove() {
        if (isEmpty()) {
            throw new RuntimeException("No se puede descolar una cola vacia.");
        }
        for (int i = 0; i < count - 1; i++) {
            array[i] = array[i + 1];
        }
        count--;
    }

    @Override
    public boolean isEmpty() {
        return count == 0;
    }

    @Override
    public IStack getFirst() {
        if (isEmpty()) {
            throw new RuntimeException("No se puede obtener pilas de una cola vacia.");
        }
        return array[0];
    }

    @Override
    public int getLenght() {
        return MAX;
    }
}
