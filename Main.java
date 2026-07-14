import java.util.*;


public class Main{
    public static void main(String[] args){
        // ArrayList
        List<Integer> list = new ArrayList<>();
        list.add(0,10);

        System.out.println(list);
        System.out.println(list.contains(5));
        System.out.println(list.size());
        System.out.println(list.isEmpty());

        // HashMap
        Map<String, Integer> map = new HashMap<>();
        map.put("a", 1);

        System.out.println(map);
    }
}
