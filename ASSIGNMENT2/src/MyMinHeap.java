public class MyMinHeap<T extends Comparable<T>> {
    private MyList<T> data;

    public MyMinHeap() {
        data = new MyArrayList<>();
    }

    private void swap(int i, int j) {
        T temp = data.get(i);
        data.set(i, data.get(j));
        data.set(j, temp);
    }

    private void heapifyUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (data.get(index).compareTo(data.get(parent)) < 0) {
                swap(index, parent);
                index = parent;
            } else {
                break;
            }
        }
    }

    public void add(T item) {
        data.add(item);
        heapifyUp(data.size() - 1);
    }

    public T peek() {
        if (isEmpty()) {
            return null;
        }
        return data.get(0);
    }

    public boolean isEmpty() {
        return data.size() == 0;
    }

    public int size() {
        return data.size();
    }

    private void heapifyDown(int index) {
        int size = data.size();
        while (index < size) {
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            int smallest = index;

            if (left < size && data.get(left).compareTo(data.get(smallest)) < 0) {
                smallest = left;
            }
            if (right < size && data.get(right).compareTo(data.get(smallest)) < 0) {
                smallest = right;
            }

            if (smallest != index) {
                swap(index, smallest);
                index = smallest;
            } else {
                break;
            }
        }
    }

    public T removeMin() {
        if (isEmpty()) {
            return null;
        }

        T min = data.get(0);
        T last = data.get(data.size() - 1);
        data.set(0, last);
        data.remove(data.size() - 1);

        if (!isEmpty()) {
            heapifyDown(0);
        }

        return min;
    }
}