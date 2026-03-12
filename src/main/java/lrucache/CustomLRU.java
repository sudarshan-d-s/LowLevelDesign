package lrucache;

import java.util.HashMap;
import java.util.Map;

public class CustomLRU<K, V> {

    private static class CustomNode<K, V> {
        K key;
        V value;
        CustomNode<K, V> next;
        CustomNode<K, V> prev;
        CustomNode(K key, V value){
            this.key = key;
            this.value = value;
        }
    }

    private final int capacity;
    private int size = 0;
    private final CustomNode<K, V> head;
    private final CustomNode<K, V> tail;
    private final Map<K, CustomNode<K, V>> lru;

    public CustomLRU(int capacity){
        if(capacity <= 0){
            throw new IllegalArgumentException("Capacity must be greater than zero!");
        }
        this.capacity = capacity;
        head = new CustomNode<K, V>(null, null);
        tail = new CustomNode<K, V>(null, null);
        head.next = tail;
        tail.prev = head;
        lru = new HashMap<>();
    }

    public V get(K key){
        if(!lru.containsKey(key)){
            return null;
        }
        CustomNode<K, V> node = lru.get(key);
        moveNodeToFront(node);
        return node.value;
    }

    public void put(K key, V value){
        CustomNode<K, V> node = lru.get(key);
        if(null != node){
            node.value = value;
            moveNodeToFront(node);
            return;
        }

        node = new CustomNode<>(key, value);
        if(size == capacity){
            CustomNode<K, V> last = tail.prev;
            removeNode(last);
            removeFromLru(last.key);
            size--;
        }
        addToFront(node);
        lru.put(key, node);
        size++;
    }

    private void moveNodeToFront(CustomNode<K, V> node){
        removeNode(node);
        addToFront(node);
    }

    private void removeNode(CustomNode<K, V> node){
        node.prev.next = node.next;
        node.next.prev = node.prev;
        node.prev = null;
        node.next = null;
    }

    private void addToFront(CustomNode<K, V> node){
        node.next = head.next;
        node.next.prev = node;
        node.prev = head;
        head.next = node;
    }


    private void removeFromLru(K key){
        lru.remove(key);
    }


    private void clearCache(){
        lru.clear();
        head.next = tail;
        tail.prev = head;
        size = 0;
    }

}
