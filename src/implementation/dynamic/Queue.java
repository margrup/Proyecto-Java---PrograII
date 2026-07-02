package implementation.dynamic;

import implementation.dynamic.node.Node;
import model.IQueue;

public class Queue implements IQueue {

    private Node first;

    @Override
    public void add(int a) {
        Node node = new Node(a, null);
        if (this.isEmpty()) {
            this.first = node;
            return;
        }
        Node candidate = this.first;
        while (candidate.getNext() != null) {
            candidate = candidate.getNext();
        }
        candidate.setNext(node);
    }

    @Override
    public void remove() {
        if(this.isEmpty()) throw new RuntimeException("The queue is empty");
        this.first = this.first.getNext();
    }

    @Override
    public boolean isEmpty() {
        return this.first == null;
    }

    @Override
    public int getFirst() {
        if(this.isEmpty()) throw new RuntimeException("The queue is empty");
        return this.first.getValue();
    }

    private Node getLast() {
        Node current = this.first;
        while(current.getNext() != null) {
            current = current.getNext();
        }
        return current;
    }
}
