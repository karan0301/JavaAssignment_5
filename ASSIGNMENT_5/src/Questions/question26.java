package Questions;

import java.lang.annotation.*;
import java.lang.reflect.*;
import java.util.*;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface JsonField {
    String value();
}

class Person {
    @JsonField("full_name")
    String name;

    @JsonField("age_years")
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

public class question26 {
    public static void main(String[] args) throws Exception {
        Person p = new Person("Karan", 21);
        Map<String, Object> jsonMap = new HashMap<>();

        for (Field field : p.getClass().getDeclaredFields()) {
            if (field.isAnnotationPresent(JsonField.class)) {
                JsonField jsonField = field.getAnnotation(JsonField.class);
                jsonMap.put(jsonField.value(), field.get(p));
            }
        }

        System.out.println(jsonMap);
    }
}
