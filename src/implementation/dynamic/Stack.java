package implementation.dynamic;

import implementation.dynamic.node.Node;
import model.IStack;

public class Stack implements IStack {

    private Node first;

    @Override
    public void add(int a) {
        this.first = new Node(a, this.first);
    }

    @Override
    public void remove() {
        if (this.first == null) throw new RuntimeException("The stack is empty");
        this.first = this.first.getNext();
    }

    @Override
    public boolean isEmpty() {
        return this.first == null;
    }

    @Override
    public int getTop() {
        if (this.first == null) throw new RuntimeException("The stack is empty");
        return this.first.getValue();
    }

    public int getMiddle() {
        return 0; //TODO
    }
}
