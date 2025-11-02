import java.util.*;

public class Main {
    public static void main(String[] args) {
        // Дан массив строк. Необходимо удалить из него все дубли,
        // оставшиеся строки объединить в одну в порядке следования в массиве.
        String[] arr = {"Java", "Python", "Java", "C++", "Python", "Go"};

        Set<String> set = new LinkedHashSet<>(Arrays.asList(arr));

        String result = String.join(" ", set);

        System.out.println(result);

    }
}
