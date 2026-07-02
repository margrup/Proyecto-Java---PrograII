package Utils;

import implementation.normal.Queue;
import implementation.normal.Stack;
import model.IQueue;
import model.IStack;

public class QueueUtils {

    /**
     * Imprime la cola tal como llega originalmente.
     * @param queue
     */
    public static void print(IQueue queue) {
        IQueue q = copy(queue);
        while (!q.isEmpty()) {
            System.out.println(q.getFirst());
            q.remove();
        }
    }

    /**
     * Devuelve la cola tal como llega originalmente.
     * @param queue
     */
    public static IQueue copy(IQueue queue) {
        IQueue copy = new Queue();
        IQueue aux = new Queue();

        while (!queue.isEmpty()) {
            aux.add(queue.getFirst());
            copy.add(queue.getFirst());
            queue.remove();
        }
        while (!aux.isEmpty()) {
            queue.add(aux.getFirst());
            aux.remove();
        }
        return copy;
    }

}
