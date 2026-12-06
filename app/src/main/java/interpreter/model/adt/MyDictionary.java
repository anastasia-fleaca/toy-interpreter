package interpreter.model.adt;

import interpreter.exceptions.ADTException;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

public class MyDictionary<K,V> implements IDictionary<K,V> {
    private final Map<K,V> dictionary =  new HashMap<K,V>();

    @Override
    public synchronized void put(K x, V y) {
        dictionary.put(x, y);
    }

    @Override
    public synchronized V lookup(K x) throws ADTException {
        if(!dictionary.containsKey(x)) throw new ADTException("the key isn't in the dictionary");
        return dictionary.get(x);
    }

    @Override
    public synchronized void update(K x, V y) throws ADTException {
        if(!dictionary.containsKey(x)) throw new ADTException("the key isn't in the dictionary");
        dictionary.put(x, y);
    }

    @Override
    public synchronized void remove(K x) throws ADTException {
        if(!dictionary.containsKey(x)) throw new ADTException("the key isn't in the dictionary");
        dictionary.remove(x);
    }

    @Override
    public synchronized Map<K,V> toMap()
    {
        return Map.copyOf(dictionary);
    }

    @Override
    public synchronized boolean isDefined(K x){
        return dictionary.containsKey(x);
    }

    @Override
    public synchronized String toString(){
        return dictionary.toString();
    }

    @Override
    public synchronized IDictionary<K, V> copy() {
        MyDictionary<K, V> cloned = new MyDictionary<>();
        cloned.dictionary.putAll(this.dictionary);
        return cloned;
    }
}


