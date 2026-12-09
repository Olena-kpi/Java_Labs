package reflection;

import java.lang.reflect.Field;

public class StringChanger {

    /* Підміняє вміст рядка text вмістом newValue через закриті поля String.
        Поле hash скидається, бо в ньому лежить старий хеш-код. */
    public static void change(String text, String newValue) throws ReflectiveOperationException {
        Field value = String.class.getDeclaredField("value");
        Field coder = String.class.getDeclaredField("coder");
        Field hash = String.class.getDeclaredField("hash");
        Field hashIsZero = String.class.getDeclaredField("hashIsZero");
        value.setAccessible(true);
        coder.setAccessible(true);
        hash.setAccessible(true);
        hashIsZero.setAccessible(true);

        value.set(text, value.get(newValue));
        coder.set(text, coder.get(newValue));
        hash.setInt(text, 0);
        hashIsZero.setBoolean(text, false);
    }
}
