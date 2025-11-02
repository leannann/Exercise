import java.util.*;
import java.util.stream.Collectors;

public class UserProcessor {

    public static List<User> processUsers(List<User> users) {
        return users.stream()
                .distinct()
                .sorted(Comparator
                        .comparingInt((User u) -> u.age).reversed()
                        .thenComparing(u -> u.name))
                .limit(5)
                .collect(Collectors.toList());
    }
}
