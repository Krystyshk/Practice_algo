import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class StepRunner {

    public static void run(Object target) {
        Class<?> clazz = target.getClass();
        Method[] methods = clazz.getDeclaredMethods();
        List<Method> stepMethods = new ArrayList<>();

        for (Method method : methods) {
            if (method.isAnnotationPresent(Step.class)) {
                // перевірка сигнатури: void + без параметрів
                if (method.getParameterCount() != 0 || method.getReturnType() != void.class) {
                    throw new StepRunnerException(
                            "Некоректний step-метод: " + method.getName() +
                                    ". Потрібно: void + без аргументів"
                    );
                }
                stepMethods.add(method);
            }
        }

        stepMethods.sort(Comparator.comparingInt(m -> m.getAnnotation(Step.class).order()));

        for (Method method : stepMethods) {
            try {
                method.setAccessible(true);
                method.invoke(target);
            } catch (InvocationTargetException e) {
                throw new StepRunnerException(
                        "Помилка під час виконання step-методу: " + method.getName(),
                        e.getCause()
                );
            } catch (Exception e) {
                throw new StepRunnerException(
                        "Не вдалося викликати step-метод: " + method.getName(),
                        e
                );
            }
        }
    }
}
