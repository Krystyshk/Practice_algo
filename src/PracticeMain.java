public class PracticeMain {

    public static void main(String[] args) {

        System.out.println("=== Завдання 1: Reflection-інспектор ===");
        ClassInfoPrinter.print(Book.class);

        System.out.println();
        System.out.println("=== Завдання 2: ServiceFactory ===");
        PaymentService cardService = ServiceFactory.create("CardPaymentService");
        cardService.pay(250.0);

        PaymentService cashService = ServiceFactory.create("CashPaymentService");
        cashService.pay(100.0);

        System.out.println();
        System.out.println("=== Завдання 3: StepRunner ===");
        SetupFlow flow = new SetupFlow();
        StepRunner.run(flow);
    }
}