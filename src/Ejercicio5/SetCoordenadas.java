package Ejercicio5;

import java.util.Random;

public class SetCoordenadas implements ISetCoordenadas {

    private static final int MAX = 10000;
    private final ICoordenada[] array;
    private int count;

    public SetCoordenadas() {
        this.array = new Coordenada[MAX];
        this.count = 0;
    }

    @Override
    public void add(ICoordenada coord) {
        if (count == MAX) throw new RuntimeException("Límite de elementos alcanzado");

        for (int i = 0; i < this.count; i++) {
            if (this.array[i].equals(coord)) {
                return;
            }
        }

        this.array[this.count] = coord;
        this.count++;
    }

    @Override
    public void remove(ICoordenada coord) {
        if (isEmpty()) throw new RuntimeException("Está vacío.");

        for (int i = 0; i < this.count; i++) {
            if (this.array[i].equals(coord)) {
                this.array[i] = this.array[this.count - 1];
                this.count--;
                return;
            }
        }
    }

    @Override
    public ICoordenada choose() {
        if (isEmpty()) throw new RuntimeException("Esta vacio.");

        int randomIndex = (new Random()).nextInt(this.count);
        return this.array[randomIndex];
    }

    @Override
    public boolean isEmpty() {
        return this.count == 0;
    }

    @Override
    public boolean isFull() {
        return this.count == MAX;
    }



}