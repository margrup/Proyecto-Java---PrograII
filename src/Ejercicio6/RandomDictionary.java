package Ejercicio6;

import java.util.HashMap;
import java.util.Random;

// Un diccionario múltiple donde cada clave puede tener múltiples valores, y al pedir un elemento por una clave, 
// se devuelve aleatoriamente uno de sus valores

// interfaz IRandomDictionary

// clase RandomDictionary
public class RandomDictionary<K, V> implements IRandomDictionary<K, V> {
    private HashMap<K, Node2_6_5<V>> dictionary;
    private Random random;

    public RandomDictionary() {
        dictionary = new HashMap<>();
        random = new Random();
    }

    @Override
    public void put(K key, V value) {
        Node2_6_5<V> node265 = new Node2_6_5<>(value, dictionary.get(key));
        dictionary.put(key, node265);
    }

    @Override
    public V get(K key) {
        Node2_6_5<V> node265 = dictionary.get(key);
        if (node265 == null) {
            return null;
        }

        // Contar la cantidad de elementos en la lista
        int count = 0;
        Node2_6_5<V> current = node265;
        while (current != null) {
            count++;
            current = current.getNext();
        }

        // Elegir un índice aleatorio
        int randomIndex = random.nextInt(count);

        // Obtener el elemento en el índice aleatorio
        current = node265;
        for (int i = 0; i < randomIndex; i++) {
            current = current.getNext();
        }

        return current.getValue();
    }

    @Override
    public boolean containsKey(K key) {
        return dictionary.containsKey(key);
    }

    @Override
    public boolean isEmpty() {
        return dictionary.isEmpty();
    }

    @Override
    public void clear() {
        dictionary.clear();
    }
}
