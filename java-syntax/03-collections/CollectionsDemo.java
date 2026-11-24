import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 03 - 集合与泛型
 *
 * 运行: ./run.sh 03
 *
 * 日常开发里用得最多的就是这一章：
 *   数组 → 定长
 *   List  → 有序可重复
 *   Set   → 不重复
 *   Map   → 键值对
 * 泛型让集合在编译期就知道装的是什么类型，取出时不用强转。
 */
public class CollectionsDemo {

    public static void main(String[] args) {

        // ===== 1. 数组 =====
        System.out.println("--- 数组 ---");
        int[] nums = {3, 1, 4, 1, 5};
        System.out.println(nums.length);                    // length 是字段，没有括号
        System.out.println(Arrays.toString(nums));          // 打印内容
        System.out.println(nums[0] + " " + nums[nums.length - 1]);

        int[] zeros = new int[3];                           // 默认值 0
        System.out.println(Arrays.toString(zeros));

        Arrays.sort(nums);                                  // 原地排序
        System.out.println("排序后: " + Arrays.toString(nums));
        System.out.println("是否包含 4: " + Arrays.binarySearch(nums, 4));   // 必须先排序

        int[] copy = Arrays.copyOf(nums, 5);
        copy[0] = 99;
        System.out.println("副本不影响原数组: " + Arrays.toString(nums));

        int[][] matrix = {{1, 2}, {3, 4}};
        System.out.println("二维数组: " + matrix[1][0] + "，行数 " + matrix.length);

        // 数组长度固定，不能增删，需要变长时用 ArrayList

        // ===== 2. List：有序、可重复 =====
        System.out.println("\n--- List ---");
        List<String> fruits = new ArrayList<>();
        fruits.add("apple");
        fruits.add(0, "banana");                     // 指定位置插入
        fruits.addAll(List.of("cherry", "date"));     // 批量追加
        System.out.println(fruits + " size=" + fruits.size());

        fruits.set(0, "blueberry");                  // 修改
        System.out.println("get(0) = " + fruits.get(0));
        fruits.remove(0);                            // 按下标删除
        fruits.remove("date");                       // 按值删除
        System.out.println("删除后: " + fruits);
        System.out.println("contains: " + fruits.contains("apple")
                + "，indexOf: " + fruits.indexOf("cherry"));

        // 注意下标重载：remove(1) 删下标，remove(Integer.valueOf(1)) 删值
        List<Integer> tricky = new ArrayList<>(List.of(10, 1, 20));
        tricky.remove(1);
        System.out.println("remove(1) 是按 下标 删: " + tricky);
        tricky.remove(Integer.valueOf(20));
        System.out.println("remove(Integer.valueOf(20)) 是按值删: " + tricky);

        // 不可变列表
        List<String> fixed = List.of("a", "b");
        // fixed.add("c");   // UnsupportedOperationException

        // ===== 3. Map：键值对 =====
        System.out.println("\n--- Map ---");
        Map<String, Integer> scores = new HashMap<>();
        scores.put("语文", 90);      // 新增
        scores.put("数学", 88);
        scores.put("数学", 95);      // 键相同就覆盖
        System.out.println(scores);

        System.out.println(scores.get("语文"));
        System.out.println(scores.get("物理"));              // 键不存在返回 null
        System.out.println(scores.getOrDefault("物理", 0));   // 带默认值
        System.out.println("containsKey: " + scores.containsKey("数学"));

        // 遍历：entrySet 最常用
        for (Map.Entry<String, Integer> e : scores.entrySet()) {
            System.out.println(e.getKey() + " -> " + e.getValue());
        }
        scores.forEach((k, v) -> System.out.println(k + " = " + v));

        // Java 8+ 的常用写法
        scores.putIfAbsent("英语", 92);
        scores.merge("数学", 5, Integer::sum);        // 存在就累加
        System.out.println("merge 后: " + scores);

        scores.remove("英语");
        System.out.println(scores.keySet() + " " + scores.values());

        // HashMap 无序，需要顺序时选 LinkedHashMap / TreeMap
        Map<String, Integer> ordered = new LinkedHashMap<>(scores);
        System.out.println("LinkedHashMap: " + ordered);

        // 嵌套：Map 里放 Map
        Map<String, Map<String, Object>> students = new HashMap<>();
        students.put("001", Map.of("name", "张三", "score", 90));
        System.out.println("嵌套取值: " + students.get("001").get("name"));

        // ===== 4. Set：元素不重复 =====
        System.out.println("\n--- Set ---");
        Set<String> tags = new HashSet<>(List.of("java", "后端", "java"));
        System.out.println("自动去重: " + tags + "，size=" + tags.size());

        Set<Integer> s1 = new HashSet<>(List.of(1, 2, 3));
        Set<Integer> s2 = new HashSet<>(List.of(3, 4, 5));

        Set<Integer> union = new HashSet<>(s1);
        union.addAll(s2);                 // 并集
        Set<Integer> inter = new HashSet<>(s1);
        inter.retainAll(s2);              // 交集
        Set<Integer> diff = new HashSet<>(s1);
        diff.removeAll(s2);               // 差集
        System.out.println("并 " + union + " 交 " + inter + " 差 " + diff);

        // ===== 5. 排序与自定义比较器 =====
        System.out.println("\n--- 排序 ---");
        List<String> words = new ArrayList<>(List.of("banana", "apple", "cherry"));
        Collections.sort(words);                          // 自然顺序
        System.out.println("字典序: " + words);
        words.sort(Comparator.reverseOrder());
        System.out.println("倒序: " + words);
        words.sort(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()));
        System.out.println("先按长度再按字典序: " + words);

        List<Integer> values = new ArrayList<>(List.of(-3, 1, -2));
        values.sort(Comparator.comparingInt(Math::abs));
        System.out.println("按绝对值: " + values);

        // ===== 6. 泛型入门 =====
        System.out.println("\n--- 泛型 ---");
        // 没有泛型时，集合里全是 Object，取出来要强转、容易出错
        // 有了泛型，编译期就限定类型，详见 05 章 Stream
        Box<Integer> intBox = new Box<>(42);
        Box<String> strBox = new Box<>("hello");
        System.out.println(intBox.get() + 1);
        System.out.println(strBox.get().length());

        // ===== 7. == 与 equals：对象比较 =====
        System.out.println("\n--- == 与 equals ---");
        String a = "hello";
        String b = "hello";              // 字面量共用常量池对象
        String c = new String("hello");  // 强制新建对象
        System.out.println("a == b: " + (a == b));
        System.out.println("a == c: " + (a == c));          // false：不是同一个对象
        System.out.println("a.equals(c): " + a.equals(c));  // true：比较内容

        Integer x = 127, y = 127;
        Integer p = 128, q = 128;
        System.out.println("127 == 127: " + (x == y));      // true：-128~127 有缓存
        System.out.println("128 == 128: " + (p == q));      // false

        // 结论：对象一律用 equals 比较内容；自定义类要重写 equals/hashCode（见 02 章）

        // ===== 8. 小练习：词频统计 =====
        System.out.println("\n--- 小练习: 词频统计 ---");
        String text = "to be or not to be that is the question";
        Map<String, Integer> counts = new HashMap<>();
        for (String w : text.split(" ")) {
            counts.put(w, counts.getOrDefault(w, 0) + 1);
        }
        List<Map.Entry<String, Integer>> entries = new ArrayList<>(counts.entrySet());
        entries.sort((e1, e2) -> Integer.compare(e2.getValue(), e1.getValue()));
        for (Map.Entry<String, Integer> e : entries) {
            System.out.println(e.getKey() + ": " + e.getValue());
        }
    }
}

/**
 * 泛型类：T 在使用时确定
 */
class Box<T> {
    private final T value;

    Box(T value) {
        this.value = value;
    }

    T get() {
        return value;
    }
}
