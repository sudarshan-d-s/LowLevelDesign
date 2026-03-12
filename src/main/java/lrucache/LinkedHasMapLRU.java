package lrucache;

import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHasMapLRU<K, V> extends LinkedHashMap<K, V> {
    private final int capacity;
    public LinkedHasMapLRU(int capacity){
        super(capacity, 0.75f, true);
        this.capacity = capacity;
    }

    @Override
    public boolean removeEldestEntry(Map.Entry<K, V> entry){
        return size() > capacity;
    }
}
