import java.util.HashMap;
import java.util.Map;

class Hash {

    public static void main(String[] arg) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Manta", 1);
        map.put("Lalitha", 2);
        map.put("Veena", 3);
        map.put("Indhira", 4);
        System.out.println(map.containsKey("Reshma"));
        map.get("Vasu");
        for (Map.Entry<String, Integer> e : map.entrySet()) {
            System.out.println(e.getKey());
            System.out.println(e.getValue());
        }
    }
}