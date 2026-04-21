public class SetupFlow {

    @Step(order = 2)
    private void connectDatabase() {
        System.out.println("Підключення до бази даних");
    }

    @Step(order = 1)
    private void loadConfig() {
        System.out.println("Завантаження конфігурації");
    }

    @Step(order = 3)
    private void startApplication() {
        System.out.println("Запуск застосунку");
    }
}
