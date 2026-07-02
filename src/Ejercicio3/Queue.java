package Ejercicio3;

import java.util.ArrayList;
import java.util.List;

public class Queue {
    private List<Integer> elementos;

    public Queue() {
        elementos = new ArrayList<>();
    }
    public void agregar(int elemento) {
        elementos.add(elemento);
    }
    public int quitar() {
        if (estaVacia()) {
            System.out.println("La cola está vacía.");
            return -1;
        } else {
            return elementos.remove(0);
        }
    }
    public boolean estaVacia() {
        return elementos.isEmpty();
    }
    public List<Integer> getElement() {
        return elementos; 
    }
    @Override
    public String toString() {
        return elementos.toString();
    }
}
