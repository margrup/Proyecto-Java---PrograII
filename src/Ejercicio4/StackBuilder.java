package Ejercicio4;

import implementation.normal.Stack;
import model.ISet;

public class StackBuilder implements IBuilder {

    private static Stack stack;

    public static Stack getInstance() {
        if (stack == null) {
            stack = new Stack();
        }
        return stack;
    }

    @Override
    public IBuilder add(int a) {
        Stack s = getInstance();
        s.add(a);
        return this;
    }

    @Override
    public IBuilder addAll(ISet set) {
        while (!set.isEmpty()) {
            int chosen = set.choose();
            add(chosen);
            set.remove(chosen);
        }
        return this;
    }

    @Override
    public <T> T build() {
        return (T) getInstance();
    }
}
