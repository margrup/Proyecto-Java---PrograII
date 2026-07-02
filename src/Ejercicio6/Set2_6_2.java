package Ejercicio6;

//Clase implementadora de ISet
public class Set2_6_2 implements ISet2_6_2 {
    private Node2_6_2 first;
    private int size;

    public Set2_6_2() {
        this.first = null; 
        this.size = 0;
    }

    @Override
    public void add(int element) {
        if (!this.contains(element)) {
            this.first = new Node2_6_2(element, this.first);
            this.size++;
        }
    }

    @Override
    public void remove(int element) {
        if (this.first == null) {
            return;
        }
        if (this.first.getValue() == element) {
            this.first = this.first.getNext();
            this.size--;
            return;
        }
        Node2_6_2 current = this.first;
        while (current.getNext() != null) {
            if (current.getNext().getValue() == element) {
                current.setNext(current.getNext().getNext());
                this.size--;
                return;
            }
            current = current.getNext();
        }
    }

    @Override
    public boolean contains(int element) {
        Node2_6_2 current = this.first;
        while (current != null) {
            if (current.getValue() == element) {
                return true;
            }
            current = current.getNext();
        }
        return false;
    }

    @Override
    public boolean isEmpty() {
        return this.size == 0;
    }

    @Override
    public int size() {
        return this.size;
    }

    @Override
    public void clear() {
        this.first = null;
        this.size = 0;
    }

    @Override
    public void printSet() {
        Node2_6_2 current = this.first;
        while (current != null) {
            System.out.print(current.getValue() + " ");
            current = current.getNext();
        }
        System.out.println();
    }

    @Override
    public Node2_6_2 getFirst() {
        return this.first;
    }
}
