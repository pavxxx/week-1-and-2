
import java.util.*;

public class Week1and2 {

    private Map<String, Integer> usernameMap = new HashMap<>();
    private Map<String, Integer> attemptFrequency = new HashMap<>();

    public boolean checkAvailability(String username) {

        attemptFrequency.put(username,
                attemptFrequency.getOrDefault(username, 0) + 1);

        return !usernameMap.containsKey(username);
    }

    public void registerUser(String username, int userId) {
        usernameMap.put(username, userId);
    }

    public List<String> suggestAlternatives(String username) {

        List<String> suggestions = new ArrayList<>();

        for (int i = 1; i <= 5; i++) {
            String candidate = username + i;

            if (!usernameMap.containsKey(candidate))
                suggestions.add(candidate);
        }

        String alt = username.replace("_", ".");
        if (!usernameMap.containsKey(alt))
            suggestions.add(alt);

        return suggestions;
    }

    public String getMostAttempted() {

        String maxUser = null;
        int max = 0;

        for (String key : attemptFrequency.keySet()) {

            int val = attemptFrequency.get(key);

            if (val > max) {
                max = val;
                maxUser = key;
            }
        }

        return maxUser;
    }

    public static void main(String[] args) {

        Week1and2 u = new Week1and2();

        u.registerUser("john_doe", 1);

        System.out.println(u.checkAvailability("john_doe"));
        System.out.println(u.checkAvailability("jane_smith"));

        System.out.println(u.suggestAlternatives("john_doe"));
    }
}