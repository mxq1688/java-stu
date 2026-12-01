import java.util.*;

/**
 * 03 - 集合与泛型
 *
 * 运行: ./run.sh 03  或  java 03-collections/CollectionsDemo.java
 */
public class CollectionsDemo {

    public static void main(String[] args) {

        // 数组
        int[] nums = {3, 1, 4, 1, 5};
        Arrays.sort(nums);
        System.out.println(Arrays.toString(nums));

        // List：有序可重复
        List<String> fruits = new ArrayList<>();
        fruits.add("apple");
        fruits.add("banana");
        System.out.println(fruits + " size=" + fruits.size());

        // Map：键值对
        Map<String, Integer> scores = new HashMap<>();
        scores.put("语文", 90);
        scores.put("数学", 88);
        scores.merge("数学", 5, Integer::sum);
        for (Map.Entry<String, Integer> e : scores.entrySet()) {
            System.out.println(e.getKey() + " -> " + e.getValue());
        }

        // Set：去重
        Set<String> tags = new HashSet<>(List.of("java", "后端", "java"));
        System.out.println("自动去重: " + tags);

        // 排序
        List<String> words = new ArrayList<>(List.of("banana", "apple", "cherry"));
        words.sort(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()));
        System.out.println("先按长度再按字典序: " + words);

        // == vs equals
        String a = "hello";
        String b = new String("hello");
        System.out.println("a == b: " + (a == b) + ", a.equals(b): " + a.equals(b));

        // 词频统计
        String text = "to be or not to be that is the question";
        Map<String, Integer> counts = new HashMap<>();
        for (String w : text.split(" ")) {
            counts.put(w, counts.getOrDefault(w, 0) + 1);
        }
        System.out.println("词频: " + counts);
    }
}
