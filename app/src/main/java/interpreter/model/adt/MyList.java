package interpreter.model.adt;

import interpreter.exceptions.ADTException;

import java.util.ArrayList;
import java.util.List;

public class MyList<T> implements IList<T> {
    private final ArrayList<T> list = new ArrayList<>();

    @Override
    public synchronized void add(T element) {
        list.add(element);
    }

    @Override
    public synchronized T get(int index) throws ADTException {
        if  (index < 0 || index >= size()) throw new ADTException("index out of bounds");
        return list.get(index);
    }

    @Override
    public synchronized int size() {
        return list.size();
    }

    @Override
    public synchronized String toString() {
        return list.toString();
    }

    @Override
    public synchronized List<T> toList() {
        return new ArrayList<>(list);
    }
}
