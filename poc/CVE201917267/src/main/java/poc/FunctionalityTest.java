package poc;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.*;

public class FunctionalityTest {
    public static void main(String[] args) throws Exception {
        ObjectMapper mapper = new ObjectMapper();

        // Test 1: Simple Map -> JSON -> Map
        Map<String,Object> map = new HashMap<>();
        map.put("name", "Alice");
        map.put("age", 30);
        String json = mapper.writeValueAsString(map);
        Map result = mapper.readValue(json, Map.class);
        System.out.println("Map round-trip: " + result);

        // Test 2: POJO -> JSON -> POJO
        Person p = new Person("Bob", 25);
        String pJson = mapper.writeValueAsString(p);
        Person p2 = mapper.readValue(pJson, Person.class);
        System.out.println("POJO round-trip: " + p2);

        // Test 3: List
        List<String> list = Arrays.asList("a","b","c");
        String listJson = mapper.writeValueAsString(list);
        List list2 = mapper.readValue(listJson, List.class);
        System.out.println("List round-trip: " + list2);
    }

    static class Person {
        public String name;
        public int age;
        public Person() {}
        public Person(String n, int a) { name=n; age=a; }
        public String toString() { return name + " (" + age + ")"; }
    }
}
