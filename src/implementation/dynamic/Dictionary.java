package implementation.dynamic;

import implementation.dynamic.node.KeyNode;
import implementation.dynamic.node.Node;
import model.IDictionary;

import java.util.Objects;

public class Dictionary implements IDictionary {

    private KeyNode first;

    @Override
    public void add(int key, int value) {
        if(isEmpty()) {
            this.first = new KeyNode(key, null, new Node(value, null));
            return;
        }

        KeyNode current = this.first;
        while(current.getNext() != null) {
            if(current.getKey() == key) {
                return;
            }
            current = current.getNext();
        }
        current.setNext(new KeyNode(key, null, new Node(value, null)));
    }

    @Override
    public void remove(int key, int value) {
        if(Objects.isNull(this.first)) {
            throw new RuntimeException("No existe el par clave-valor");
        }
        if(this.first.getNext() == null) {
            if(this.first.getKey() == key) {
                if(this.first.getValues().getValue() == value) {
                    this.first = null;
                } else {
                    throw new RuntimeException("Existe la clave pero el valor no coincide");
                }
            }
            return;
        }

        KeyNode backup = this.first;
        KeyNode current = this.first.getNext();
        while(current.getNext() != null) {
            if(current.getKey() == key) {
                if(this.first.getValues().getValue() == value) {
                    backup.setNext(current.getNext());
                } else {
                    throw new RuntimeException("Existe la clave pero el valor no coincide");
                }
                return;
            }
            current = current.getNext();
        }

        if(current.getKey() == key) {
            if(this.first.getValues().getValue() == value) {
                backup.setNext(current.getNext());
            } else {
                throw new RuntimeException("Existe la clave pero el valor no coincide");
            }
            return;
        }
        throw new RuntimeException("No existe el par clave-valor");
    }

    @Override
    public Set getKeys() {
        Set keys = new Set();
        KeyNode current = this.first;
        while(current != null) {
            keys.add(current.getKey());
            current = current.getNext();
        }
        return keys;
    }

    @Override
    public int getValue(int key) {
        KeyNode current = this.first;
        while(current != null) {
            if(current.getKey() == key) {
                return current.getValues().getValue();
            }
            current = current.getNext();
        }
        throw new RuntimeException("No se encontró la clave");
    }

    @Override
    public boolean isEmpty() {
        return this.first == null;
    }
}
