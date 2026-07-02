package Utils;

import implementation.normal.PriorityQueue;
import implementation.normal.Queue;
import implementation.normal.Set;
import implementation.normal.Stack;
import model.IQueue;
import model.ISet;
import model.IStack;

public class StackUtils {

    /**
     * Imprime una pila
     *
     * @param stack
     */
    public static void print(IStack stack) {
        IStack copy = copy(stack);
        while (!copy.isEmpty()) {
            System.out.println(copy.getTop());
            copy.remove();
        }
    }


    /**
     * Copia y devuelve una pila invertida.
     *
     * @param stack la pila a invertir.
     * @return una copia invertida de la pila original.
     */
    public static IStack revert(IStack stack) {
        IStack copy = new Stack();
        IStack aux = new Stack();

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
     * Copia una pila sin alterar la pila original.
     *
     * @param stack la pila a copiar.
     * @return una copia de la pila original.
     */
    public static IStack copy(IStack stack) { //O(C + C + 3C + 2C + 2C) = O(9C)
        IStack copy = new Stack(); //C
        IStack aux = new Stack(); //C

        while (!stack.isEmpty()) { //O(3C)
            copy.add(stack.getTop()); //O(C)
            aux.add(stack.getTop()); //O(C)
            stack.remove(); //O(C)
        }

        while (!copy.isEmpty()) { //O(2C)
            stack.add(copy.getTop()); //O(C)
            copy.remove(); //O(C)
        }

        while (!aux.isEmpty()) { //O(2C)
            copy.add(aux.getTop()); //O(C)
            aux.remove(); //O(C)
        }

        return copy;
    }

    /**
     * Remueve duplicados de la pila.
     *
     * @param s la pila de entrada.
     * @return una nueva pila sin duplicados.
     */
    public static int size(IStack s) { //O(9C + C + C) = O(11C)
        Stack copy = (Stack) copy(s); //O(9C)
        int count = 0; //C
        while (!copy.isEmpty()) {
            copy.remove(); //O(C)
            count++;
        }
        return count;
    }

    /**
     * Remueve duplicados de la pila.
     *
     * @param s la pila de entrada.
     * @return una nueva pila sin duplicados.
     */
    public static IStack removeDuplicates(IStack s) { //O( C + C + 9C + 11C + C + N * C + 3 C) = O(N)
        ISet set = new Set(); //C
        IStack result = new Stack(); //C
        Stack copy = (Stack) copy(s); //O(9C)
        int size = size(s); //O(11)

        if (size <= 1) return s; //O(C)

        while (!copy.isEmpty()) { //O(N * C)
            set.add(copy.getTop()); // O(N)
            copy.remove(); //O(C)
        }

        while (!set.isEmpty()) { //O(3C)
            int chosen = set.choose(); //O(C)
            result.add(chosen); //O(C)
            set.remove(chosen); //O(C)
        }

        return result;
    }

    /**
     * Ordena una pila en orden ascendente.
     *
     * @param stack la pila a ordenar.
     * @return una nueva pila ordenada.
     */
    public static IStack sort(IStack stack) { //O( N * N * 2C * 9C) = O(N^2)
        PriorityQueue queue = new PriorityQueue(); // C
        IStack sortedStack = new Stack(); // C
        IStack copy = copy(stack); //O(9C)

        while (!copy.isEmpty()) { //O(N)
            int value = copy.getTop(); //O(C)
            queue.add(value, value); //O(n)
            copy.remove(); //O(C)
        }

        while (!queue.isEmpty()) { //O(N)
            sortedStack.add(queue.getFirst()); //O(C)
            queue.remove(); //O(n)
        }

        return sortedStack;
    }
}