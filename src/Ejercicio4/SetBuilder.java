package Ejercicio4;

import implementation.normal.Set;
import model.ISet;

public class SetBuilder implements IBuilder {

    private static Set set;

    private static Set getInstance() {
        if (set == null) {
            set = new Set();
        }
        return set;
    }

    public ISet get() {
        return getInstance();
    }

    @Override
    public IBuilder add(int a) {
        Set set = getInstance();
        set.add(a);
        return this;
    }

    @Override
    public IBuilder addAll(ISet set) {
        while(!set.isEmpty()) {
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
