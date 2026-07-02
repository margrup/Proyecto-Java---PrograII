package Ejercicio6;

// Superconjunto (o conjunto universal). A parte de las operaciones de un conjunto normal, debe contar
// con un método que reciba una instancia del Set y devuelva true si es subconjunto. Debe contar con
// un segundo método que permite calcular el conjunto complemento del recibido por parámetro. Debe
// ser precondición que no se puede calcular el complemento de un conjunto que no es subconjunto del
// superconjunto.

import java.util.HashSet;

//Clase implementadora de IUniversalSet
public class UniversalSet extends Set2_6_2 implements IUniversalSet {
    private HashSet<Integer> set;

    public UniversalSet() {
        this.set = new HashSet<>();
        for (int i = 1; i <= 10; i++) {
            this.set.add(i);
        }
    }

    @Override
    public boolean isSubset(ISet2_6_2 other) {
        Node2_6_2 current = ((Set2_6_2) other).getFirst();
        while (current != null) {
            if (!this.set.contains(current.getValue())) {
                return false;
            }
            current = current.getNext();
        }
        return true;
    }

    @Override
    public Set2_6_2 complement(Set2_6_2 other) {
        if (!this.isSubset(other)) {
            throw new IllegalArgumentException("The set is not a subset of the universal set");
        }
        Set2_6_2 complement = new Set2_6_2(); // Crear un nuevo conjunto
        // Iterar sobre el conjunto universal y agregar los elementos que no estén en el conjunto recibido
        for (int i = 1; i <= 10; i++) {
            if (!other.contains(i)) {
                complement.add(i);
            }
        }
        return complement;
    }
}