package Ejercicio6;

// 3. Cola dinámica cíclica doblemente enlazada. Los métodos que posee deben usar esta propiedad para
// disminuir la complejidad computacional.

//Clase CircDoubLinkQueue
public class CircDoubLinkQueue implements IQueue2_6_3 {
    private Node2_6_3 last;
    private int size;

    public CircDoubLinkQueue() {
        this.last = null;
        this.size = 0;
    }

    @Override
    public void enqueue(int element) {
        Node2_6_3 newNode = new Node2_6_3(element, null, null);
        if (this.isEmpty()) {
            newNode.setNext(newNode);
            newNode.setPrevious(newNode);
        } else {
            newNode.setNext(this.last.getNext());
            newNode.setPrevious(this.last);
            this.last.setNext(newNode);
            newNode.getNext().setPrevious(newNode);
        }
        this.last = newNode;
        this.size++;
    }

    @Override
    public int dequeue() {
        if (!this.isEmpty()) {
            int element = this.last.getNext().getValue();
            if (this.size == 1) {
                this.last = null;
            } else {
                this.last.setNext(this.last.getNext().getNext());
                this.last.getNext().setPrevious(this.last);
            }
            this.size--;
            return element;
        }
        return -1;
    }

    @Override
    public int front() {
        if (!this.isEmpty()) {
            return this.last.getNext().getValue();
        }
        return -1;
    }

    @Override
    public boolean isEmpty() {
        return this.last == null;
    }

    @Override
    public int size() {
        return this.size;
    }
}


