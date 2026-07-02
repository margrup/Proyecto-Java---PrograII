package Ejercicio6;

//Codigo de la interfaz IMultiSet
public interface IMultiSet {
    void add(int a, int b);
    void remove(int a);
    boolean isEmpty();
    int count(); 
    int size(); 
    void printMultiSet();
    void clear();
}
