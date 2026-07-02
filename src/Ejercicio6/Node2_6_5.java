package Ejercicio6;

// clase Node
class Node2_6_5<V> {
    private V value;
    private Node2_6_5<V> next;

    public Node2_6_5(V value, Node2_6_5<V> next) {
        this.value = value;
        this.next = next;
    }

    public V getValue() {
        return value;
    }

    public Node2_6_5<V> getNext() {
        return next;
    }

    public void setNext(Node2_6_5<V> next) {
        this.next = next;
    }
}

