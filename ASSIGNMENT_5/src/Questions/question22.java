package Questions;

import java.lang.annotation.*;
import java.lang.reflect.*;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface Info {
    String author();
    double version();
}

@Info(author = "Karan", version = 1.2)
class DemoClass {
    void display() {
        System.out.println("Inside DemoClass");
    }
}

public class question22 {
    public static void main(String[] args) {
        Class<DemoClass> obj = DemoClass.class;
        if (obj.isAnnotationPresent(Info.class)) {
            Info info = obj.getAnnotation(Info.class);
            System.out.println("Author: " + info.author());
            System.out.println("Version: " + info.version());
        }
    }
}
