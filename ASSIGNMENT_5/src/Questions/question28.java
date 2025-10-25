package Questions;

import java.lang.annotation.*;
import java.lang.reflect.*;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface Execute {
    int times();
}

class Task {
    @Execute(times = 3)
    void showMessage() {
        System.out.println("Executing task...");
    }
}

public class question28 {
    public static void main(String[] args) throws Exception {
        Task t = new Task();
        for (Method m : t.getClass().getDeclaredMethods()) {
            if (m.isAnnotationPresent(Execute.class)) {
                Execute ex = m.getAnnotation(Execute.class);
                for (int i = 0; i < ex.times(); i++) {
                    m.invoke(t);
                }
            }
        }
    }
}
