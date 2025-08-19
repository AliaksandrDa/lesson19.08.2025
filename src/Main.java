//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.HashMap;
import java.util.Map;

/**
 *
 *
 *
 */

public class Main {

    public static void main(String[] args) {
        for (String arg : args) {      // через оконо конфигураций можно добавить путь к объекту args
            System.out.println(arg);
        }

        Map<String, String> allEvns = System.getenv();
        System.out.println(allEvns);

        String value = System.getenv("JAVA_TEST");          // вызов переменной из Windows (Мой компьютер / Свойства / сопутствующие параметры)
        System.out.println(value);

        System.out.println(System.getenv("USER"));          // вызов переменной из конфигурации IntelliJIdea
        System.out.println(System.getenv("PASSWORD"));

    }
}