import java.util.Map;
import java.util.HashMap;

public class PhoneNumber {
    public static void main(String[] args) {
        long[] numbers = {9876543210L, 0, 3129152000L, 9094567890L, 3034061234L, 0, 0, 8133774578L};
        String[] names = {"Adam Smith", "George Washington", "Alexander Hamilton", "Thomas Payne",
                "Betsy Ross", "Martha Washington", "Deborah Sampson", "Patience Wright"};

        Map<String, Long> phoneBook = new HashMap<String, Long>();

        for (int i = 0; i < names.length; i++) {
            phoneBook.put(names[i], numbers[i]);
        }

        System.out.println(phoneBook);

        phoneBook.replace("Thomas Payne", 98888L);

        System.out.println(phoneBook);

        System.out.println(phoneBook.containsKey("Paul Rever"));


    }
}
