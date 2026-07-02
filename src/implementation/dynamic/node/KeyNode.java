package implementation.dynamic.node;

public class KeyNode {

    private int key;
    private KeyNode next;
    private Node value;

    public KeyNode() {}

    public KeyNode(int key, KeyNode next, Node value) {
        this.key = key;
        this.next = next;
        this.value = value;
    }

    public int getKey() {
        return key;
    }

    public void setKey(int key) {
        this.key = key;
    }

    public KeyNode getNext() {
        return next;
    }

    public void setNext(KeyNode next) {
        this.next = next;
    }

    public Node getValues() {
        return value;
    }

    public void setValue(Node value) {
        this.value = value;
    }
}
