public class ServiceFactory {

    public static PaymentService create(String className) {
        try {
            Class<?> clazz = Class.forName(className);
            Object obj = clazz.getDeclaredConstructor().newInstance();

            if (!(obj instanceof PaymentService)) {
                throw new RuntimeException("Клас не реалізує PaymentService: " + className);
            }

            return (PaymentService) obj;
        } catch (Exception e) {
            throw new RuntimeException("Не вдалося створити сервіс: " + className, e);
        }
    }
}
