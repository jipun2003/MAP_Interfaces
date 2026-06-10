import java.util.Map;
import java.util.TreeMap;

public class DictionaryTreeMap {
    public static void main(String[] args) {
        TreeMap<String, String> dictionary = new TreeMap<>();
        dictionary.put("Apple", "A fruit that is red, green, or yellow.");
        dictionary.put("Book", "A collection of written pages.");
        dictionary.put("Computer", "An electronic device for processing data.");
        dictionary.put("Dog", "A domestic animal kept as a pet.");
        dictionary.put("Elephant", "The largest land animal.");
        System.out.println("Dictionary Entries (Alphabetical Order):");
        for (Map.Entry<String, String> entry : dictionary.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}