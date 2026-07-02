package Ejercicio2;

import implementation.normal.Stack;
import model.IStack;

public class StackGenericUtils {

    /**
     * Imprimir stack
     *
     * @param stack
     */
    public static <T> void print(IStackGeneric<T> stack) {
        IStackGeneric<T> copy = copy(stack);
        while (!copy.isEmpty()) {
            System.out.println(copy.getTop());
            copy.remove();
        }
    }

    /**
     * Copia y devuelve original
     *
     * @param stack
     * @return devuelve la pila invertida
     */
    public static <T> IStackGeneric<T> revert(IStackGeneric<T> stack) {
        IStackGeneric<T> copy = new StackGeneric<>();
        IStackGeneric<T> aux = new StackGeneric<>();

        while (!stack.isEmpty()) {
            copy.add(stack.getTop());
            aux.add(stack.getTop());
            stack.remove();
        }

        while (!copy.isEmpty()) {
            stack.add(copy.getTop());
            copy.remove();
        }
        return aux;
    }

    /**
     * Devuelve copia invertida a la ingresada originalmente en Main.
     *
     * @param stack
     * @return devuelve la pila invertida
     */
    public static <T> IStackGeneric<T> copy(IStackGeneric<T> stack) {
        IStackGeneric<T> copy = new StackGeneric<>();
        IStackGeneric<T> aux = new StackGeneric<>();

        while (!stack.isEmpty()) {
            copy.add(stack.getTop());
            aux.add(stack.getTop());
            stack.remove();
        }

        while (!copy.isEmpty()) {
            stack.add(copy.getTop());
            copy.remove();
        }

        while (!aux.isEmpty()) {
            copy.add(aux.getTop());
            aux.remove();
        }

        return copy;
    }
}
