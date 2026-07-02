package Ejercicio6;
import java.util.HashMap;

//Conjunto con repetidos. Es un conjunto de duplas, donde cada elemento tiene asociada una cantidad.

//Clase MultiSet

public class MultiSet implements IMultiSet {
    private Node2_6_4 first;
    private int size;
    private HashMap<Integer, Node2_6_4> map;

    public MultiSet() {
        this.first = null;
        this.size = 0;
        this.map = new HashMap<>();
    }

    @Override
    public void add(int a, int b) {
        if (b <= 0) {
            return;
        }
        if (this.map.containsKey(a)) {
            Node2_6_4 node264 = this.map.get(a);
            node264.count += b;
        } else {
            this.first = new Node2_6_4(a, b, this.first);
            this.map.put(a, this.first);
            this.size++;
        }
    }

    @Override
    public void remove(int a) {
        if (!this.map.containsKey(a)) {
            return;
        }
        Node2_6_4 node264 = this.map.get(a);
        node264.count--;
        if (node264.count == 0) {
            this.map.remove(a);
            this.size--;
        }
    }

    @Override
    public boolean isEmpty() {
        return this.size == 0;
    }

    @Override
    public int count() {
        return this.size;
    }

    @Override
    public int size() {
        return this.size;
    }

    @Override
    public void clear() {
        this.first = null;
        this.size = 0;
        this.map.clear();
    }

    @Override
    public void printMultiSet() {
        Node2_6_4 current = this.first;
        while (current != null) {
            System.out.println(current.getValue() + " " + current.getCount());
            current = current.getNext();
        }
    }
}