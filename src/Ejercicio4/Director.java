package Ejercicio4;

import model.ISet;

public class Director {

    public IBuilder addElement(IBuilder builder, int a) {
        return builder.add(a);
    }

    public IBuilder addMultipleElements(IBuilder builder, ISet set) {
        return builder.addAll(set);
    }

    public <T> T build(IBuilder builder) {
        return builder.build();
    }

}
