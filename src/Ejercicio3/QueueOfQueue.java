package Ejercicio3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QueueOfQueue {
    private List<Queue> colas;

    public QueueOfQueue() {
        colas = new ArrayList<>();
    }

    public void agregarCola(Queue cola) {
        colas.add(cola);
    }

    public List<List<Integer>> concatenate() {
        List<List<Integer>> concatenada = new ArrayList<>();
        for (Queue cola : colas) {
            concatenada.add(cola.getElement());
        }
        return concatenada;
    }

    public List<Integer> flat() {
        List<Integer> flat = new ArrayList<>();
        for (Queue cola : colas) {
            flat.addAll(cola.getElement());
        }
        return flat;
    }

    public void invertirColas() {
        Collections.reverse(colas);
    }

    public void invertirElementos() {
        for (Queue cola : colas) {
            Collections.reverse(cola.getElement());
        }
    }
}
