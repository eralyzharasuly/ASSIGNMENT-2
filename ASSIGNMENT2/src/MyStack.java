import java.util.Iterator;

public class MyStack<T> implements Iterable<T> {
    private MyList<T> data;

    public MyStack() {
        data = new MyLinkedList<>();
    }

    public boolean empty(){
        return data.size() == 0;
    }

    public int size(){
        return data.size();
    }

    public T peek(){
        return data.getLast();
    }

    public T push(T item) {
        data.addLast(item);
        return item;
    }

    public T pop(){
        T item = data.getLast();
        data.removeLast();
        return item;
    }

    @Override
    public Iterator<T> iterator() {
        return data.iterator();
    }
}
