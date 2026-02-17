import java.util.*;

public class Main {
    public static void main(String[] args) {

        HashMap<String, Integer> students = new HashMap<>();

        // 1. Put
        students.put("Aida", 85);
        students.put("Azat", 92);
        students.put("Dana", 77);

        System.out.println("Map: " + students);
        System.out.println("Size: " + students.size());

        // 2. Get & ContainsKey
        if (students.containsKey("Aida")) {
            System.out.println("Aida score: " + students.get("Aida"));
        }

        System.out.println("Mira score: " + students.getOrDefault("Mira", -1));

        // 3. Update Existing Value
        Integer oldValue = students.put("Dana", 80);
        System.out.println("Old Dana score: " + oldValue);
        System.out.println("Updated Map: " + students);

        // 4. Remove by Key
        students.remove("Azat");
        System.out.println("After removing Azat: " + students);

        // 5. isEmpty & clear
        System.out.println("Is empty before clear: " + students.isEmpty());
        students.clear();
        System.out.println("Is empty after clear: " + students.isEmpty());

// reinsert for next tasks
        students.put("Aida", 85);
        students.put("Azat", 92);
        students.put("Dana", 80);

        // 6. getOrDefault
        System.out.println("Mira score: " + students.getOrDefault("Mira", -1));
        System.out.println("Aida score: " + students.getOrDefault("Aida", -1));

        // 7. putIfAbsent
        students.putIfAbsent("Aida", 90);
        students.putIfAbsent("Mira", 88);
        System.out.println("After putIfAbsent: " + students);

        // 8. replace
        students.replace("Aida", 85, 86);
        students.replace("Aida", 91);
        System.out.println("After replace: " + students);

        // 9. Iterate
        System.out.println("Keys:");
        for (String key : students.keySet()) {
            System.out.println(key);
        }

        System.out.println("Values:");
        for (Integer value : students.values()) {
            System.out.println(value);
        }

        System.out.println("Entries:");
        for (Map.Entry<String, Integer> entry : students.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }

        // 10. Count scores >= 80
        int count = 0;
        for (Integer score : students.values()) {
            if (score >= 80) {
                count++;
            }
        }
        System.out.println("Students with score >= 80: " + count);

        // 11. Find max score
        int maxScore = 0;
        String topStudent = "";

        for (Map.Entry<String, Integer> entry : students.entrySet()) {
            if (entry.getValue() > maxScore) {
                maxScore = entry.getValue();
                topStudent = entry.getKey();
            }
        }

        System.out.println("Top student: " + topStudent + " with score " + maxScore);


        class Task12_WordFrequency {
            public static void main(String[] args) {

                String text = "Java is fun and Java is powerful and fun";
                text = text.toLowerCase();

                String[] words = text.split(" ");
                HashMap<String, Integer> map = new HashMap<>();

                for (String word : words) {
                    map.put(word, map.getOrDefault(word, 0) + 1);
                }

                System.out.println(map);
            }
        }

        String str13 = "Mississippi".toLowerCase();
        HashMap<Character, Integer> map13 = new HashMap<>();

        for (char c : str13.toCharArray()) {
            map13.put(c, map13.getOrDefault(c, 0) + 1);
        }

        System.out.println(map13);

        String[] words14 = {"hi", "book", "java", "sun", "loop", "map"};
        HashMap<Integer, ArrayList<String>> map14 = new HashMap<>();

        for (String word : words14) {
            int len = word.length();
            map14.computeIfAbsent(len, k -> new ArrayList<>()).add(word);
        }

        System.out.println(map14);

        String str15 = "swiss";
        HashMap<Character, Integer> map15 = new HashMap<>();

        for (char c : str15.toCharArray()) {
            map15.put(c, map15.getOrDefault(c, 0) + 1);
        }

        for (char c : str15.toCharArray()) {
            if (map15.get(c) == 1) {
                System.out.println("First non-repeating: " + c);
                break;
            }
        }

        int[] nums16 = {2, 7, 11, 15};
        int target16 = 9;

        HashMap<Integer, Integer> map16 = new HashMap<>();

        for (int i = 0; i < nums16.length; i++) {
            int diff = target16 - nums16[i];

            if (map16.containsKey(diff)) {
                System.out.println("Indices: " + map16.get(diff) + ", " + i);
                break;
            }

            map16.put(nums16[i], i);
        }

        String[] fruits17 = {"apple", "banana", "apple", "orange", "banana", "kiwi"};
        HashMap<String, Integer> map17 = new HashMap<>();

        for (String fruit : fruits17) {
            map17.put(fruit, map17.getOrDefault(fruit, 0) + 1);
        }

        for (String key : map17.keySet()) {
            if (map17.get(key) > 1) {
                System.out.println("Duplicate: " + key);
            }
        }

        HashMap<String, Integer> m1 = new HashMap<>();
        m1.put("Aida", 85);
        m1.put("Azat", 92);

        HashMap<String, Integer> m2 = new HashMap<>();
        m2.put("Azat", 92);
        m2.put("Aida", 85);

        System.out.println("Equals: " + m1.equals(m2));
        System.out.println("Hash1: " + m1.hashCode());
        System.out.println("Hash2: " + m2.hashCode());

        HashMap<String, Integer> students19 = new HashMap<>();
        students19.put("Aida", 85);
        students19.put("Azat", 55);
        students19.put("Dana", 60);

        students19.entrySet().removeIf(e -> e.getValue() < 60);

        System.out.println(students19);

        HashMap<String, Integer> s1 = new HashMap<>();
        s1.put("Aida", 40);
        s1.put("Azat", 35);
        s1.put("Dana", 50);

        HashMap<String, Integer> s2 = new HashMap<>();
        s2.put("Azat", 10);
        s2.put("Dana", 5);
        s2.put("Mira", 45);

        for (String key : s2.keySet()) {
            s1.merge(key, s2.get(key), Integer::sum);
        }

        System.out.println(s1);

        HashMap<String, Integer> students21 = new HashMap<>();
        students21.put("Aida", 90);
        students21.put("Azat", 90);
        students21.put("Dana", 80);

        HashMap<Integer, ArrayList<String>> inverted21 = new HashMap<>();

        for (String key : students21.keySet()) {
            int value = students21.get(key);
            inverted21.computeIfAbsent(value, k -> new ArrayList<>()).add(key);
        }

        System.out.println(inverted21);

        String text22 = "java is fun and java is powerful and java";
        String[] words22 = text22.split(" ");

        HashMap<String, Integer> map22 = new HashMap<>();

        for (String word : words22) {
            map22.put(word, map22.getOrDefault(word, 0) + 1);
        }

        ArrayList<Map.Entry<String, Integer>> list22 =
                new ArrayList<>(map22.entrySet());

        list22.sort((a, b) -> b.getValue() - a.getValue());

        System.out.println("Top 2:");
        for (int i = 0; i < 2; i++) {
            System.out.println(list22.get(i));
        }





















    }
}

