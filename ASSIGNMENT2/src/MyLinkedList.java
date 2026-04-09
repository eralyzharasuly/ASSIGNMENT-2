import java.util.Iterator;

public class MyLinkedList<T> implements MyList<T> {
    private int size = 0;
    private MyNode head;
    private MyNode tail;

    class MyNode{
        MyNode prev;
        T data;
        MyNode next;

        MyNode(T data){
            this.prev = null;
            this.data = data;
            this.next = null;
        }
    }

    @Override
    public void add(T item) {
        MyNode newItem = new MyNode(item);
        if(head == null){
            head = tail = newItem;
        }else{
            newItem.prev = tail;
            tail.next = newItem;
            tail = newItem;
        }
        size++;
    }

    @Override
    public void set(int index, T item) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        MyNode current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        current.data = item;
    }

    @Override
    public void add(int index, T item) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        if (size == 0) {
            add(item);
        }
        else if (index == 0) {
            addFirst(item);
        }
        else if (index == size) {
            addLast(item);
        }
        else {
            MyNode newNode = new MyNode(item);
            MyNode current = head;
            for (int i = 0; i < index; i++) {
                current = current.next;
            }
            MyNode previous = current.prev;

            previous.next = newNode;
            newNode.prev = previous;
            newNode.next = current;
            current.prev = newNode;
            size++;
        }
    }

    @Override
    public void addFirst(T item) {
        MyNode newNode = new MyNode(item);
        if (size == 0) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        size++;
    }

    @Override
    public void addLast(T item) {
        MyNode newNode = new MyNode(item);
        if (size == 0) {
            head = tail = newNode;
        } else {
            newNode.prev = tail;
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    @Override
    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        MyNode current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }

    @Override
    public T getFirst() {
        if (size == 0) {
            throw new IndexOutOfBoundsException("List is empty");
        }
        return head.data;
    }

    @Override
    public T getLast() {
        if (size == 0) {
            throw new IndexOutOfBoundsException("List is empty");
        }
        return tail.data;
    }

    @Override
    public void remove(int index) {
        if (size == 0) {
            throw new IndexOutOfBoundsException("List is empty");
        }
        if(size == 1){
            removeFirst();
        }else if(index == 0){
            removeFirst();
        }else if(index == size - 1){
            removeLast();
        }else{
            MyNode current = head;
            for (int i = 0; i < index; i++) {
                current = current.next;
            }
            MyNode previous = current.prev;
            current = current.next;
            previous.next = current;
            current.prev = previous;
            size--;
        }
    }

    @Override
    public void removeFirst() {
        if (size == 0) {
            throw new IndexOutOfBoundsException("List is empty");
        }
        if(size == 1){
            head = tail = null;
        }else{
            MyNode current = head.next;
            current.prev = null;
            head = current;
        }
        size--;
    }

    @Override
    public void removeLast() {
        if (size == 0) {
            throw new IndexOutOfBoundsException("List is empty");
        }
        if(size == 1){
            head = tail = null;
        }else{
            MyNode current = tail.prev;
            current.next = null;
            tail = current;
        }
        size--;
    }

    @Override
    public void sort() {
        Object[] arr = toArray();
        for (int i = 0; i < size - 1; i++) {
            for (int j = 0; j < size - 1 - i; j++) {
                Comparable<T> a = (Comparable<T>) arr[j];
                if (a.compareTo((T) arr[j + 1]) > 0) {
                    Object temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        MyNode current = head;
        for (int i = 0; i < size; i++) {
            current.data = (T) arr[i];
            current = current.next;
        }
    }

    @Override
    public int indexOf(Object object) {
        MyNode current = head;
        for(int i = 0; i < size; i++){
            if(current.data.equals(object)){
                return i;
            }
            current = current.next;
        }
        return -1;
    }

    @Override
    public int lastIndexOf(Object object) {
        MyNode current = tail;
        for(int i = size - 1; i >= 0; i--){
            if(current.data.equals(object)){
                return i;
            }
            current = current.prev;
        }
        return -1;
    }

    @Override
    public boolean exists(Object object) {
        MyNode current = head;
        for(int i = 0; i < size; i++){
            if(current.data.equals(object)){
                return true;
            }
            current = current.next;
        }
        return false;
    }

    @Override
    public Object[] toArray() {
        Object[] result = new Object[size];
        MyNode current = head;
        for (int i = 0; i < size; i++){
            result[i] = current.data;
            current = current.next;
        }
        return result;
    }

    @Override
    public void clear() {
        head = tail = null;
        size =0;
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
        MyNode current = head;

        @Override
        public boolean hasNext() {
            return current != null;
        }

        @Override
        public T next() {
            T data = current.data;
            current = current.next;
            return data;
        }
    }
}
