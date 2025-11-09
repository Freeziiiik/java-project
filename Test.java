public class Test {
    public static void main(String[] args) {
        Cache<String> cache = new Cache<>(3);
        cache.add("a");
        cache.add("b");
        cache.add("c");
        System.out.println(cache.getFirst());
        System.out.println(cache.getLast());
        System.out.println(cache.getItemByIndex(1));
        cache.add("d");
        System.out.println(cache.getFirst());
        System.out.println(cache.exists("c"));
        System.out.println(cache.remove("c"));
        System.out.println(cache.exists("c"));
    }
}