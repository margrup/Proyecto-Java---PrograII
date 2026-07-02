package Ejercicio6;

//Interfaz IUniversalSet
public interface IUniversalSet extends ISet2_6_2 {
    boolean isSubset(ISet2_6_2 other);
    Set2_6_2 complement(Set2_6_2 other);
}
