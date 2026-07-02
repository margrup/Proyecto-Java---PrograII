package Ejercicio2;

import java.util.Arrays;
import java.util.Random;

public class SetGeneric<T> implements ISetGeneric<T> {

    private static final int MAX = 10000;
    private final T[] array;
    private int count;


    public SetGeneric() {
        this.array = (T[]) new Object[MAX];
        this.count = 0;
    }

    @Override
    public void add(T a) {
        if (count == MAX) throw new RuntimeException("Limite de elementos alcanzado");

        for (int i = 0; i < this.count; i++) {
            if (this.array[i].equals(a)) {
                return;
            }
        }

        this.array[this.count] = a;
        this.count++;
    }

    @Override
    public void remove(T a) {
        if (isEmpty()) throw new RuntimeException("Esta vacio.");

        for (int i = 0; i < this.count; i++) {
            if (this.array[i].equals(a)) {
                this.array[i] = this.array[this.count - 1];
                this.count--;
                return;
            }
        }
    }

    @Override
    public boolean isEmpty() {
        return this.count == 0;
    }

    @Override
    public T choose() {
        if (isEmpty()) throw new RuntimeException("Esta vacio.");

        int randomIndex = (new Random()).nextInt(this.count);
        return this.array[randomIndex];
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SetGeneric<?> set = (SetGeneric<?>) o;
        if (count != set.count) return false;

        T[] array1Copy = Arrays.copyOf(array, count);
        T[] array2Copy = (T[]) Arrays.copyOf(set.array, set.count);
        Arrays.sort(array1Copy);
        Arrays.sort(array2Copy);

        return Arrays.equals(array1Copy, array2Copy);
    }
}