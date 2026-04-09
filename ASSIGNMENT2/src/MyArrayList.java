import java.util.Iterator;

public class MyArrayList<T> implements MyList<T>{
    private Object[] elements;
    private int size = 0;
    private int capacity;

    public MyArrayList(){
        capacity = 5;
        elements = new Object[capacity];
    }

    public MyArrayList(int initialCapacity){
        elements = new Object[initialCapacity];
        capacity = initialCapacity;
    }

    @Override
    public void add(T item) {
        if(size == capacity){
            increasingCapacity();
        }
        elements[size++] = item;
    }

    private void increasingCapacity(){
        Object[] newArray = new Object[elements.length*2];
        for (int i = 0; i < size; i++){
            newArray[i] = elements[i];
        }
        capacity = elements.length*2;
        elements = newArray;
    }

    @Override
    public void set(int index, T item) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        elements[index] = item;
    }

    @Override
    public void add(int index, T item) {
        if(size == capacity){
            increasingCapacity();
        }
        for (int i = size; i > index; i--) {
            elements[i] = elements[i - 1];
        }
        elements[index] = item;
        size++;
    }

    @Override
    public void addFirst(T item) {
        add(0, item);
    }

    @Override
    public void addLast(T item) {
        add(item);
    }

    @Override
    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        return (T) elements[index];
    }

    @Override
    public T getFirst() {
        if (size==0) {
            throw new IndexOutOfBoundsException("This array doesn't have elements");
        }
        return (T) elements[0];
    }

    @Override
    public T getLast() {
        if (size==0) {
            throw new IndexOutOfBoundsException("This array doesn't have elements");
        }
        return (T) elements[size-1];
    }

    @Override
    public void remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        for (int i = index; i < size-1; i++){
            elements[i] = elements[i+1];
        }
        removeLast();
    }

    @Override
    public void removeFirst() {
        remove(0);
    }

    @Override
    public void removeLast() {
        if (size==0) {
            throw new IndexOutOfBoundsException("This array doesn't have elements");
        }
        elements[size - 1] = null;
        size--;
    }

    @Override
    public void sort() {
        for (int i = 0; i < size-1; i++){
            for (int j = 0; j < size-1-i; j++){
                Comparable<T> a = (Comparable<T>) elements[j];
                if (a.compareTo((T) elements[j+1]) > 0) {
                    swap(j, j + 1);
                }
            }
        }
    }

    public void swap(int i, int j){
        Object x = elements[i];
        elements[i] = elements[j];
        elements[j] = x;
    }

    @Override
    public int indexOf(Object object) {
        for (int i = 0; i < size; i++){
            if (elements[i] == null && object == null) {
                return i;
            }
            if(elements[i].equals(object)){
                return i;
            }
        }
        return -1;
    }

    @Override
    public int lastIndexOf(Object object) {
        for (int i = size-1; i >= 0; i--){
            if (elements[i] == null && object == null) {
                return i;
            }
            if(elements[i].equals(object)){
                return i;
            }
        }
        return -1;
    }

    @Override
    public boolean exists(Object object) {
        for (int i = 0; i < size; i++) {
            if (elements[i] == null && object == null) {
                return true;
            }
            if (elements[i] != null && elements[i].equals(object)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public Object[] toArray() {
        Object[] result = new Object[size];
        for (int i = 0; i < size; i++) {
            result[i] = elements[i];
        }
        return result;
    }

    @Override
    public void clear() {
        for (int i = 0; i < size; i++){
            elements[i] = null;
        }
        size = 0;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public Iterator<T> iterator() {
        return new MyIterator();
    }

    private class MyIterator implements Iterator<T> {
        private int currentIndex = 0;

        @Override
        public boolean hasNext() {
            return currentIndex < size;
        }

        @Override
        public T next() {
            return (T) elements[currentIndex++];
        }
    }
}
