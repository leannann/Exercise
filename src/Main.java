import java.util.Arrays;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        List<User> users = Arrays.asList(
                new User("Andrew", 30),
                new User("Peter", 40),
                new User("Andrew", 30),
                new User("Olga", 25),
                new User("Dennis", 50),
                new User("Anna", 45),
                new User("Roman", 50),
                new User("Masha", 33),
                new User("Natasha", 50)
        );

        List<User> result = UserProcessor.processUsers(users);
        result.forEach(System.out::println);

    }
}