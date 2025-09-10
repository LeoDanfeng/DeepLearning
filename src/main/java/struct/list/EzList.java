package struct.list;

public interface EzList<T> extends Iterable<T>{
    void add(T o);
    T get(int index);
    void remove(int index);
    void remove(Object o);
    int size();
}
