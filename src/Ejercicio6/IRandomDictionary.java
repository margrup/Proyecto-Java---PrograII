package Ejercicio6;

public interface IRandomDictionary<K, V> {
    void put(K key, V value);
    V get(K key);
    boolean containsKey(K key);
    boolean isEmpty();
    void clear();
}
