package Ejercicio1;

import Utils.StackUtils;
import implementation.normal.Stack;
import model.IStack;

public class QueueOSUtil {
    public static QueueOfStacks copy(QueueOfStacks queueOS) {
        QueueOfStacks copy1 = new QueueOS(queueOS.getLenght());
        QueueOfStacks copy2 = new QueueOS(queueOS.getLenght());

        while (!queueOS.isEmpty()) {
            copy1.add(StackUtils.copy(queueOS.getFirst()));
            copy2.add(StackUtils.copy(queueOS.getFirst()));
            queueOS.remove();
        }

        while (!copy1.isEmpty()) {
            queueOS.add(copy1.getFirst());
            copy1.remove();
        }
        return copy2;

    }

    public static int traza(QueueOfStacks queueOS) {  // O(n^2)
        QueueOfStacks copy = copy(queueOS);  // O(n^2)
        int n = copy.getLenght();  // O(1)
        int traza = 0;  // O(1)

        for (int i = 0; i < n; i++) {  // O(n)
            IStack columna = copy.getFirst();  // O(1)
            copy.remove();  // O(1)

            // Obtener el elemento en la posición (i, i)
            int count = 0;  // O(1)
            int elemento = 0;  // O(1)
            while (count <= i) {  // O(i)
                elemento = columna.getTop();  // O(1)
                count++;  // O(1)
                columna.remove();  // O(1)
            }

            traza += elemento;  // O(1)
        }

        return traza;  // O(1)
    }



    public static QueueOS transpuesta(QueueOfStacks queueOS) {  // O(n^2)
        int n = queueOS.getLenght();  // O(1)
        QueueOfStacks copy = copy(queueOS);  // O(n^2)
        QueueOS result = new QueueOS(queueOS.getLenght());  // O(1)

        // Se crea un array vacío para cada columna futura (que serán filas en la traspuesta)
        IStack[] stacks = new Stack[n];  // O(1)
        for (int i = 0; i < n; i++) {  // O(n)
            stacks[i] = new Stack();  // O(1)
        }

        // Llenar las pilas con los elementos apropiados
        for (int i = 0; i < n; i++) {  // O(n)
            IStack a = copy.getFirst();  // O(1)
            copy.remove();  // O(1)
            for (int j = 0; j < n; j++) {  // O(n)
                int b = a.getTop();  // O(1)
                a.remove();  // O(1)
                stacks[j].add(b);  // O(1)
            }
        }

        for (int i = 0; i < n; i++) {  // O(n)
            stacks[i] = StackUtils.revert(stacks[i]);  // O(n)
        }

        for (int i = 0; i < n; i++) {  // O(n)
            result.add(stacks[i]);  // O(1)
        }

        return result;  // O(1)
    }


    public static QueueOfStacks sumaMatrices(QueueOfStacks queueOS1, QueueOfStacks queueOS2) {  // O(n^2)
        QueueOfStacks copy1 = copy(queueOS1);  // O(n^2)
        QueueOfStacks copy2 = copy(queueOS2);  // O(n^2)
        int n = queueOS1.getLenght();  // O(1)

        // Comprobamos que las matrices tengan igual tamaño
        if (n != queueOS2.getLenght()) {  // O(1)
            throw new IllegalArgumentException("Las matrices deben tener el mismo tamaño.");  // O(1)
        }

        QueueOfStacks result = new QueueOS(n);  // O(1)

        for (int i = 0; i < n; i++) {  // O(n)
            IStack stack1 = copy1.getFirst();  // O(1)
            IStack stack2 = copy2.getFirst();  // O(1)
            IStack resultStack = new Stack();  // O(1)

            copy1.remove();  // O(1)
            copy2.remove();  // O(1)

            // Sumamos elemento a elemento los numeros que tiene el stack1 y el stack2
            while (!stack1.isEmpty() && !stack2.isEmpty()) {  // O(n)
                int sum = stack1.getTop() + stack2.getTop();  // O(1)
                stack1.remove();  // O(1)
                stack2.remove();  // O(1)
                resultStack.add(sum);  // O(1)
            }

            // Invertimos la pila para que el orden quede correcto
            IStack finalStack = StackUtils.revert(resultStack);  // O(n)

            result.add(finalStack);  // O(1)
        }

        return result;  // O(1)
    }
}
