package Utils;

import implementation.normal.Set;
import implementation.normal.Stack;
import model.ISet;
import model.IStack;

public class SetUtils {

    /**
     * Imprime un SET
     *
     * @param set
     */
    public static void print(ISet set) {
        while (!set.isEmpty()) {
            int element = set.choose();
            System.out.println(element);
            set.remove(element);
        }
    }

    /**
     * Copia y devuelve SET
     *
     * @param set
     */
    public static ISet copy(ISet s) {
        ISet copy = new Set();
        ISet aux = new Set();

        while (!s.isEmpty()) {
            int chosen = s.choose();
            copy.add(chosen);
            aux.add(chosen);
            s.remove(chosen);
        }

        while (!aux.isEmpty()) {
            int chosen = aux.choose();
            s.add(chosen);
            aux.remove(chosen);
        }

        return copy;
    }

}
