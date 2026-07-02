package Ejercicio2;

public class SetGenericUtils {

    /**
     * Imprimir set
     *
     * @param set
     */
    public static <T> void print(ISetGeneric<T> set) {
        ISetGeneric<T> copy = copy(set);
        while (!copy.isEmpty()) {
            T element = copy.choose();
            System.out.println(element);
            copy.remove(element);
        }
    }

    /**
     * Copia y devuelve el conjunto
     *
     * @param set
     */
    public static <T> ISetGeneric<T> copy(ISetGeneric<T> set) {
        ISetGeneric<T> copy = new SetGeneric<>();
        ISetGeneric<T> aux = new SetGeneric<>();

        while (!set.isEmpty()) {
            T chosen = set.choose();
            copy.add(chosen);
            aux.add(chosen);
            set.remove(chosen);
        }

        while (!aux.isEmpty()) {
            T chosen = aux.choose();
            set.add(chosen);
            aux.remove(chosen);
        }

        return copy;
    }
}