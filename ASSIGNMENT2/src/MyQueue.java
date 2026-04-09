import java.util.Iterator;

public class MyQueue<T> implements Iterable<T> {
    private MyList<T> data;

    public MyQueue() {
        data = new MyLinkedList<>();
    }

    public boolean empty(){
        return data.size() == 0;
    }

    public int size(){
        return data.size();
    }

    public T peek(){
        return data.getFirst();
    }

    public T enqueue(T item){
        data.addLast(item);
        return item;
    }

    public T dequeue() {
        if (empty()) {
            throw new IllegalStateException("Queue is empty");
        }
        T item = data.getFirst();
        data.removeFirst();
        return item;
    }

    @Override
    public Iterator<T> iterator() {
        return data.iterator();
    }
}
