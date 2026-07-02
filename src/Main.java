import Ejercicio1.QueueOS;
import Ejercicio1.QueueOfStacks;
import Ejercicio2.SetGeneric;
import Ejercicio2.SetGenericUtils;
import Ejercicio2.StackGeneric;
import Ejercicio2.StackGenericUtils;
import Ejercicio3.Queue;
import Ejercicio3.QueueOfQueue;
import Ejercicio4.*;
import Ejercicio5.*;
import Ejercicio6.*;
import Ejercicio7.PriorityQueueUtils;
import Utils.*;
import implementation.normal.PriorityQueue;
import implementation.normal.Set;
import implementation.normal.Stack;
import model.IPriorityQueue;
import model.IQueue;
import model.ISet;
import model.IStack;

import java.util.Random;


public class Main {
    public static void main(String[] args) {

        //Ejercicio1();
        //Ejercicio2();
        //Ejercicio3();
        //Ejercicio4();
        //Ejercicio5();
        //Ejercicio2_6_1();
        //Ejercicio2_6_2();
        //Ejercicio2_6_3();
        //Ejercicio2_6_4();
        //Ejercicio2_6_5();
        //Ejercicio7();
    }


    public static void Ejercicio1() {
        IStack stack1 = new Stack();
        stack1.add(3);
        stack1.add(7);
        stack1.add(2);
        stack1.add(8);

        IStack stack2 = new Stack();
        stack2.add(2);
        stack2.add(8);
        stack2.add(4);
        stack2.add(9);

        IStack stack3 = new Stack();
        stack3.add(5);
        stack3.add(4);
        stack3.add(7);
        stack3.add(9);

        IStack stack4 = new Stack();
        stack4.add(2);
        stack4.add(4);
        stack4.add(5);
        stack4.add(6);

        IStack stack5 = new Stack();
        stack5.add(4);
        stack5.add(1);
        stack5.add(7);
        stack5.add(4);

        IStack stack6 = new Stack();
        stack6.add(7);
        stack6.add(8);
        stack6.add(9);
        stack6.add(3);

        IStack stack7 = new Stack();
        stack7.add(4);
        stack7.add(3);
        stack7.add(6);
        stack7.add(8);

        IStack stack8 = new Stack();
        stack8.add(8);
        stack8.add(4);
        stack8.add(7);
        stack8.add(2);

        QueueOfStacks matrix = new QueueOS(4);

        matrix.add(stack1);
        matrix.add(stack2);
        matrix.add(stack3);
        matrix.add(stack4);

        QueueOfStacks matrix2 = new QueueOS(4);

        matrix2.add(stack4);
        matrix2.add(stack5);
        matrix2.add(stack6);
        matrix2.add(stack7);

        //int traza = QueueOSUtil.traza(matrix);
        //QueueOfStacks traspuesta = QueueOSUtil.transpuesta(matrix2);
        //QueueOfStacks suma = QueueOSUtil.sumaMatrices(matrix, matrix2);
    }


    public static void Ejercicio2() {
        int[] elementos = new int[]{ 100, 1, 2, 8, 45 };

        StackGeneric<Integer> pila = new StackGeneric<>();
        for (int i = 0; i < elementos.length; i++) {
            pila.add(elementos[i]);
        }

        System.out.println("Imprimir Fila: ");
        StackGenericUtils.print(pila);
        System.out.println("Imprimir Fila revertida: ");
        StackGenericUtils.print(StackGenericUtils.revert(pila));

        SetGeneric<Integer> set = new SetGeneric<>();

        for (int i = 0; i < elementos.length; i++) {
            set.add(elementos[i]);
        }

        System.out.println("Set original:");
        SetGenericUtils.print(set);
        System.out.println("Set copiado:");
        SetGenericUtils.print(SetGenericUtils.copy(set));

    }


    
    public static void Ejercicio3() {
        QueueOfQueue colaDeColas = new QueueOfQueue();

        Queue cola1 = new Queue();
        cola1.agregar(1);
        cola1.agregar(2);
        cola1.agregar(3);

        Queue cola2 = new Queue();
        cola2.agregar(4);
        cola2.agregar(5);
        cola2.agregar(6);

        Queue cola3 = new Queue();
        cola3.agregar(7);
        cola3.agregar(8);
        cola3.agregar(9);

        colaDeColas.agregarCola(cola1);  
        colaDeColas.agregarCola(cola2);
        colaDeColas.agregarCola(cola3);
        
        System.out.println(" ");
        System.out.println("concatenate:");
        System.out.println(colaDeColas.concatenate());
        System.out.println(" ");

        System.out.println("flat:");
        System.out.println(colaDeColas.flat());
        System.out.println(" ");

        colaDeColas.invertirColas();

        colaDeColas.invertirElementos();
        System.out.println("reverseWithDepth:");
        System.out.println(colaDeColas.concatenate());
        System.out.println(" ");       

    }


    public static void Ejercicio4() {
        int[] elements = new int[]{ 100, 1, 2, 8, 45 };

        Director d = new Director();
        IBuilder setBuilder = new SetBuilder();
        IBuilder stackBuilder = new StackBuilder();
        ISet setToAdd = new Set();

        for (int i = 0; i < elements.length; i++) {
            setToAdd.add(elements[i]);
        }

        setBuilder = d.addElement(setBuilder, 10001);
        setBuilder = d.addMultipleElements(setBuilder, SetUtils.copy(setToAdd));
        stackBuilder = d.addElement(stackBuilder, 78);
        stackBuilder = d.addMultipleElements(stackBuilder, SetUtils.copy(setToAdd));

        System.out.println("Set:");
        SetUtils.print(d.build(setBuilder));

        System.out.println("Stack:");
        StackUtils.print(d.build(stackBuilder));

        IQueue q = new QueueEjercico4(100, 1, 2, 8, 45);
        System.out.println("Cola:");
        QueueUtils.print(q);

    }


    public static void Ejercicio5() {

        // Algoritmos y complejidad - Ejercicio 1
        int[] elementos = new int[]{ 100, 1, 2, 8, 45, 45, 45, 3, 2 };

        IStack pila = new Stack();
        for (int i = 0; i < elementos.length; i++) {
            pila.add(elementos[i]);
        }

        System.out.println("Imprimir Fila: ");
        StackUtils.print(pila);

        pila = StackUtils.removeDuplicates(pila);
        pila = StackUtils.sort(pila);
        // Complejidad del remove y el sort: O(N^3)

        System.out.println("Imprimir Fila sin repetidos y ordenada: ");
        StackUtils.print(pila);

        ICoordenada cNotInside = new Coordenada(2, 3); //Para chequear
        ICoordenada cInside = new Coordenada(1, 1);
        IRegion region = new Region();
        region.add(new Coordenada(2,2));

        IMontecarlo m = new Montecarlo();
        System.out.println("La coordenada se guardó: " + m.save(region, cNotInside));
        System.out.println("La coordenada se guardó: " + m.save(region, cInside));

        ISetCoordenadas s = new SetCoordenadas();
        Random random = new Random();

        while (!s.isFull()) {
            double x = random.nextInt();
            double y = random.nextInt();
            ICoordenada coord = new Coordenada(x, y);

            s.add(coord);
        }

        System.out.println("Aproximación de PI: " +  m.getPI(s, region)); // Área del cuadrado: 1000 * 1000 = 1000000


    }



    public static void Ejercicio2_6_1 () {
        // Crear una pila limitada con una capacidad de 5
        LimitedStack stack = new LimitedStack(5);

        // Añadir elementos a la pila
        stack.add(10);
        stack.add(20);
        stack.add(30);
        stack.add(40);
        stack.add(50);

        // Intentar añadir un elemento cuando la pila está llena
        stack.add(60);

        // Imprimir la pila
        System.out.println("Contenido de la pila:");
        stack.printStack();

        // Obtener el tope de la pila
        System.out.println("Tope de la pila: " + stack.getTop());

        // Remover elementos de la pila
        stack.remove();
        stack.remove();

        // Imprimir la pila después de remover elementos
        System.out.println("Contenido de la pila después de remover elementos:");
        stack.printStack();

        // Verificar si la pila está vacía
        System.out.println("¿La pila está vacía? " + stack.isEmpty());

        // Remover todos los elementos restantes
        stack.remove();
        stack.remove();
        stack.remove();

        // Intentar remover un elemento de una pila vacía
        stack.remove();

        // Verificar nuevamente si la pila está vacía
        System.out.println("¿La pila está vacía después de remover todos los elementos? " + stack.isEmpty());
    }


    public static void Ejercicio2_6_2 () {
        // Crear un conjunto universal con elementos del 1 al 10
        UniversalSet universalSet = new UniversalSet();

        // Crear un conjunto normal y añadir algunos elementos
        Set2_6_2 setA = new Set2_6_2();
        setA.add(1);
        setA.add(2);
        setA.add(3);
        setA.add(4);

        // Crear otro conjunto normal con elementos que no son todos parte del conjunto universal
        Set2_6_2 setB = new Set2_6_2();
        setB.add(5);
        setB.add(11);

        // Imprimir conjuntos
        System.out.println("Conjunto A:");
        setA.printSet();

        System.out.println("Conjunto B:");
        setB.printSet();

        // Verificar si setA es subconjunto del conjunto universal
        System.out.println("¿El conjunto A es un subconjunto del conjunto universal? " + universalSet.isSubset(setA));

        // Verificar si setB es subconjunto del conjunto universal
        System.out.println("¿El conjunto B es un subconjunto del conjunto universal? " + universalSet.isSubset(setB));

        // Calcular el complemento de setA en el conjunto universal
        if (universalSet.isSubset(setA)) {
            Set2_6_2 complementA = universalSet.complement(setA);
            System.out.println("Complemento del conjunto A en el conjunto universal:");
            complementA.printSet();
        }

        // Intentar calcular el complemento de setB en el conjunto universal
        try {
            Set2_6_2 complementB = universalSet.complement(setB);
            System.out.println("Complemento del conjunto B en el conjunto universal:");
            complementB.printSet();
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void Ejercicio2_6_3 () {
        CircDoubLinkQueue queue = new CircDoubLinkQueue();

        // Enqueue elementos en la cola
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);

        // Imprimir el elemento al frente de la cola
        System.out.println("Elemento al frente de la cola: " + queue.front());

        // Dequeue elementos de la cola y mostrar el estado
        System.out.println("Dequeue: " + queue.dequeue());
        System.out.println("Dequeue: " + queue.dequeue());

        // Mostrar el tamaño de la cola
        System.out.println("Tamaño de la cola: " + queue.size());

        // Imprimir el elemento al frente de la cola después de algunos dequeue
        System.out.println("Elemento al frente de la cola: " + queue.front());

        // Enqueue más elementos
        queue.enqueue(50);
        queue.enqueue(60);

        // Mostrar el tamaño de la cola después de más enqueues
        System.out.println("Tamaño de la cola: " + queue.size());

        // Dequeue todos los elementos restantes
        while (!queue.isEmpty()) {
            System.out.println("Dequeue: " + queue.dequeue());
        }

        // Intentar hacer dequeue en una cola vacía
        System.out.println("Dequeue en una cola vacía: " + queue.dequeue());
    }


    public static void Ejercicio2_6_4 () {
        MultiSet multiSet = new MultiSet();

        // Añadir elementos al MultiSet
        multiSet.add(1, 5);
        multiSet.add(2, 3);
        multiSet.add(3, 2);
        multiSet.add(1, 2); // Añadir más cantidad al elemento 1

        // Imprimir el contenido del MultiSet
        System.out.println("Contenido del MultiSet:");
        multiSet.printMultiSet();

        // Verificar el tamaño del MultiSet
        System.out.println("Tamaño del MultiSet: " + multiSet.size());

        // Remover una cantidad del elemento 2
        multiSet.remove(2);
        System.out.println("Contenido del MultiSet después de remover una cantidad del elemento 2:");
        multiSet.printMultiSet();

        // Remover todo el elemento 3
        multiSet.remove(3);
        multiSet.remove(3);
        System.out.println("Contenido del MultiSet después de remover todas las cantidades del elemento 3:");
        multiSet.printMultiSet();

        // Verificar si el MultiSet está vacío
        System.out.println("¿El MultiSet está vacío? " + multiSet.isEmpty());

        // Remover más elementos
        multiSet.remove(1);
        multiSet.remove(1);
        multiSet.remove(1);
        multiSet.remove(1);
        multiSet.remove(1);
        multiSet.remove(1); // Intentar remover un elemento no existente

        System.out.println("Contenido del MultiSet después de remover todas las cantidades del elemento 1:");
        multiSet.printMultiSet();

        // Verificar el tamaño del MultiSet después de las operaciones
        System.out.println("Tamaño del MultiSet después de todas las operaciones: " + multiSet.size());

        // Verificar si el MultiSet está vacío después de todas las operaciones
        System.out.println("¿El MultiSet está vacío después de todas las operaciones? " + multiSet.isEmpty());
    }

    public static void Ejercicio2_6_5 () {
        RandomDictionary<String, String> randomDictionary = new RandomDictionary<>();

        // Añadir elementos al diccionario
        randomDictionary.put("fruta", "manzana");
        randomDictionary.put("fruta", "pera");
        randomDictionary.put("fruta", "banana");
        randomDictionary.put("fruta", "naranja");

        randomDictionary.put("verdura", "lechuga");
        randomDictionary.put("verdura", "tomate");
        randomDictionary.put("verdura", "zanahoria");

        randomDictionary.put("animal", "perro");
        randomDictionary.put("animal", "gato");

        // Obtener y imprimir valores aleatorios de las claves
        System.out.println("Valor aleatorio para 'fruta': " + randomDictionary.get("fruta"));
        System.out.println("Valor aleatorio para 'fruta': " + randomDictionary.get("fruta"));
        System.out.println("Valor aleatorio para 'verdura': " + randomDictionary.get("verdura"));
        System.out.println("Valor aleatorio para 'verdura': " + randomDictionary.get("verdura"));
        System.out.println("Valor aleatorio para 'animal': " + randomDictionary.get("animal"));
        System.out.println("Valor aleatorio para 'animal': " + randomDictionary.get("animal"));

        // Verificar si el diccionario contiene ciertas claves
        System.out.println("¿El diccionario contiene la clave 'fruta'? " + randomDictionary.containsKey("fruta"));
        System.out.println("¿El diccionario contiene la clave 'postre'? " + randomDictionary.containsKey("postre"));

        // Verificar si el diccionario está vacío
        System.out.println("¿El diccionario está vacío? " + randomDictionary.isEmpty());

        // Limpiar el diccionario
        randomDictionary.clear();
        System.out.println("¿El diccionario está vacío después de limpiarlo? " + randomDictionary.isEmpty());
    }

    public static void Ejercicio7() {
        IPriorityQueue pq = new PriorityQueue();
        pq.add(2, 2);
        pq.add(3, 3);
        pq.add(7, 7);
        pq.add(1, 1);
        pq.add(4, 4);
        pq.add(44, 4);
        pq.add(41, 1);

        System.out.println("Original:");
        PriorityQueueUtils.print(pq);

        System.out.println("Editada:");
        IPriorityQueue pqEdited = PriorityQueueUtils.edit(pq, 3, 8);
        PriorityQueueUtils.print(pqEdited);
    }

}
