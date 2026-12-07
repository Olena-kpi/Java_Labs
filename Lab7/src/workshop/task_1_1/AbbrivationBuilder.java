package workshop.task_1_1;

import java.util.List;
import java.util.Objects;

/**
 * Created by olenasyrota on 6/28/16.
 */
public class AbbrivationBuilder {


    /* Складає абревіатуру з перших літер слів списку. Порожні рядки та null пропускаються. */
    public static String build(List<String> list) {
        StringBuilder result = new StringBuilder();
        list.stream()
                .filter(Objects::nonNull)
                .filter(word -> !word.isEmpty())
                .forEach(word -> result.append(word.charAt(0)));
        return result.toString();
    }

}
