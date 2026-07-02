package implementation.dynamic;

import implementation.dynamic.node.PriorityNode;
import model.IPriorityQueue;

import java.util.Objects;

public class PriorityQueue implements IPriorityQueue {

    private PriorityNode first;

    /*
    @Override
    public void add(int a, int priority) {
        if (this.isEmpty()) {
            this.first = new PriorityNode(a, priority);
            return;
        }

        if (this.first.getNext() == null) { // 1 element
            if (this.first.getPriority() > priority) {
                this.first = new PriorityNode(a, priority, this.first);
            } else {
                this.first.setNext(new PriorityNode(a, priority));
            }
            return;
        }

        // n elements

        // 1° check first element:
        if (this.first.getPriority() > priority) {
            this.first = new PriorityNode(a, priority, this.first);
            return;
        }

        PriorityNode backup = this.first;
        PriorityNode candidate = this.first.getNext();
        while (candidate.getNext() != null) {
            if (candidate.getPriority() > priority) {
                backup.setNext(new PriorityNode(a, priority, candidate));
                return;
            }
            candidate = candidate.getNext();
        }
        if (candidate.getPriority() > priority) {
            backup.setNext(new PriorityNode(a, priority, candidate));
        } else {
            candidate.setNext(new PriorityNode(a, priority));
        }
    }
     */

    @Override
    public void add(int a, int priority) {
        if(this.isEmpty() || this.first.getPriority() > priority) {
            this.first = new PriorityNode(a, priority, this.first);
            return;
        }

        PriorityNode last = this.getLast();
        if(last.getPriority() <= priority) {
            last.setNext(new PriorityNode(a, priority, null));
            return;
        }

        PriorityNode candidate = this.first;
        PriorityNode current = this.first.getNext();
        while(current != null) {
            if(current.getPriority() > priority) {
                candidate.setNext(new PriorityNode(a, priority, current));
                break;
            }
            candidate = current;
            current = current.getNext();
        }
    }

    @Override
    public void remove() {
        if(this.isEmpty()) throw new RuntimeException("The queue is empty");
        this.first = this.first.getNext();
    }

    @Override
    public boolean isEmpty() {
        return Objects.isNull(this.first);
    }

    @Override
    public int getFirst() {
        if(this.isEmpty()) throw new RuntimeException("The queue is empty");
        return this.first.getValue();
    }

    @Override
    public int getPriority() {
        if(this.isEmpty()) throw new RuntimeException("The queue is empty");
        return this.first.getPriority();
    }

    private PriorityNode getLast() {
        PriorityNode current = this.first;
        while(current.getNext() != null) {
            current = current.getNext();
        }
        return current;
    }
}
