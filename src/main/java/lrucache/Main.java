package lrucache;

public class Main {

    public static void main(String[] args) {

        // LRU functionality test
        LinkedHasMapLRU<Integer, String> linkedHasMapLRU = new LinkedHasMapLRU<>(5);
        linkedHasMapLRU.put(1, "one");
        linkedHasMapLRU.put(2, "two");
        linkedHasMapLRU.put(3, "three");
        linkedHasMapLRU.put(4, "four");
        linkedHasMapLRU.put(5, "five");
        System.out.println(linkedHasMapLRU.get(5));
        linkedHasMapLRU.put(6, "six");
        System.out.println(linkedHasMapLRU.get(4));
    }

}
