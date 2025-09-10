package struct.list;

import java.util.Iterator;
import java.util.Objects;

public class QuickSearchList<T> implements EzList<T> {

    private Object[] array;
    private int size;
    private double loadFactor = 0.75;
    public QuickSearchList() {
        array = new Object[16];
    }

    @Override
    public void add(T o) {
        array[size] = o;
        size++;
        resize();
    }

    @Override
    public T get(int index) {
        if (index < 0 || index >= size) throw new ArrayIndexOutOfBoundsException();
        return (T)array[index];
    }

    @Override
    public void remove(int index) {
        if (index < 0 || index >= size) throw new ArrayIndexOutOfBoundsException();
        System.arraycopy(array, index + 1, array, index, size - index - 1);
        array[size-1] = null;
        size--;
        resize();
    }

    @Override
    public void remove(Object o) {
        for (int i = 0; i < size; i++) {
            if (Objects.equals(array[i], o)) {
                remove(i);
                return;
            }
        }
    }

    private void resize() {
        if (size >= array.length * loadFactor) {
            Object[] newArray = new Object[array.length * 2];
            System.arraycopy(array, 0, newArray, 0, size);
            array = newArray;
        } else if (size <= array.length / 4) {
            Object[] newArray = new Object[array.length / 2];
            System.arraycopy(array, 0, newArray, 0, size);
            array = newArray;
        }
    }

    @Override
    public int size() {
        return size;
    }

    private Object[] generateCopy() {
        Object[] objects = new Object[size];
        System.arraycopy(array, 0, objects, 0, size);
        return objects;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            int current = 0;
            final Object[] copy = generateCopy();
            @Override
            public boolean hasNext() {
                return current < copy.length;
            }

            @Override
            public T next() {
                T next = (T)copy[current];
                current++;
                return next;
            }
        };
    }
}
