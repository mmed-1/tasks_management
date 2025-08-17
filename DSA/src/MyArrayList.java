import java.util.Iterator;

public class MyArrayList<T> implements Iterable<T> {
    private final T[] elements;
    private final int capacity;
    private int index = 0;

    @SuppressWarnings("unchecked")
    public MyArrayList(int capacity) {
        this.capacity = capacity;
        this.elements = (T[]) new Object[this.capacity];
    }

    public T[] getAll() {
        return this.elements;
    }

    public int length() {
        return this.index;
    }

    public void add(T element) throws ArrayIndexOutOfBoundsException {
        if(index >= this.capacity)
            throw new ArrayIndexOutOfBoundsException();
        this.elements[index] = element;
        index++;
    }

    public boolean delete(int position) throws ArrayIndexOutOfBoundsException {
        if(position < 0)
            throw new ArrayIndexOutOfBoundsException();
        else if(position >= index)
            return false;
        for (int i=position; i<this.length()-1; i++)
            this.elements[i] = this.elements[i+1];
        this.elements[--index] = null;
        return true;
    }

    public T get(int index) {
        if(index < 0 || index > this.length())
            throw new ArrayIndexOutOfBoundsException();
        return elements[index];
    }

    public boolean isEmpty() {
        return this.index == 0;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private int current = 0;
            @Override
            public boolean hasNext() {
                return current < index;
            }
            @Override
            public T next() {
                return elements[current++];
            }
        };
    }
}
