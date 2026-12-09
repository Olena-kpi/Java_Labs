package app;

import java.util.Locale;
import java.util.ResourceBundle;

public class Messages {

    private static ResourceBundle bundle = ResourceBundle.getBundle("location.messages", Locale.forLanguageTag("uk"));

    public static void setLanguage(String languageTag) {
        bundle = ResourceBundle.getBundle("location.messages", Locale.forLanguageTag(languageTag));
    }

    /* Якщо в тексті є %s, на його місце підставляється значення з args. */
    public static String get(String key, Object... args) {
        return String.format(bundle.getString(key), args);
    }
}
