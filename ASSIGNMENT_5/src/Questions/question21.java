package Questions;

import java.lang.annotation.*;
import java.lang.reflect.*;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface MinLength {
    int value();
}

class User {
    @MinLength(5)
    String username;

    User(String username) {
        this.username = username;
    }
}

public class question21 {
    public static void main(String[] args) throws Exception {
        User u = new User("abc");
        for (Field field : u.getClass().getDeclaredFields()) {
            if (field.isAnnotationPresent(MinLength.class)) {
                MinLength min = field.getAnnotation(MinLength.class);
                String val = (String) field.get(u);
                if (val.length() < min.value()) {
                    System.out.println("Validation failed: " + field.getName() + " is shorter than " + min.value());
                } else {
                    System.out.println("Validation passed for " + field.getName());
                }
            }
        }
    }
}
