public class TestCache {
    public static void main(String[] args) {
        Cache<String> cache = new Cache<>(3);

        cache.add("A");
        cache.add("B");
        cache.add("C");
        System.out.println("Первый: " + cache.getFirst());   
        System.out.println("Последний: " + cache.getLast()); 

        cache.add("D"); 
        System.out.println("Первый (после добавления): " + cache.getFirst()); 

        System.out.println("B существует? " + cache.exists("B")); 
        System.out.println("A существует? " + cache.exists("A")); 

        System.out.println("Удаляю C: " + cache.remove("C")); 
        System.out.println("Удаляю A: " + cache.remove("A")); 

        System.out.println("Элемент с индексом 1: " + cache.getItemByIndex(1)); 
    }
}
