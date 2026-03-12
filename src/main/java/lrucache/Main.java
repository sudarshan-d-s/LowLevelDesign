package lrucache;

public class Main {

    public static void main(String[] args) {

        // LRU functionality test
//        testLinkedHasMapLRU();
//        System.out.println();
        // LRU functionality test
        testCustomLRU();
    }

    private static void testLinkedHasMapLRU(){
        LinkedHasMapLRU<Integer, String> linkedHasMapLRU = new LinkedHasMapLRU<>(5);
        linkedHasMapLRU.put(1, "one");
        linkedHasMapLRU.put(2, "two");
        linkedHasMapLRU.put(3, "three");
        linkedHasMapLRU.put(4, "four");
        linkedHasMapLRU.put(5, "five");
        System.out.println(linkedHasMapLRU.get(5));
        linkedHasMapLRU.put(6, "six");
        System.out.println(linkedHasMapLRU.get(1));
    }

    private static void testCustomLRU(){
        CustomLRU<Integer, String> customLRU = new CustomLRU<>(5);
        customLRU.put(1, "one");
        customLRU.put(2, "two");
        customLRU.put(3, "three");
        customLRU.put(4, "four");
        customLRU.put(5, "five");
        System.out.println(customLRU.get(5));
        customLRU.put(6, "six");
        System.out.println(customLRU.get(1));
    }

}
