import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public class Main {

    // ════════════════════════════════════════════════════════════════════
    //  ЗАВДАННЯ 1 — утиліта для паралельного запуску задач
    // ════════════════════════════════════════════════════════════════════

    // Запускає всі Runnable паралельно та очікує завершення кожного через join().
    // Після виконання методу всі задачі гарантовано завершені.
    static void runAndWait(List<Runnable> tasks) throws InterruptedException {
        List<Thread> threads = new java.util.ArrayList<>();

        for (Runnable task : tasks) {
            Thread t = new Thread(task);
            threads.add(t);
            t.start();
        }

        for (Thread t : threads) {
            t.join();
        }
    }

    // ════════════════════════════════════════════════════════════════════
    //  ЗАВДАННЯ 2 — утиліти для тестування складу
    // ════════════════════════════════════════════════════════════════════

    // Запускає два потоки, кожен резервує amount одиниць, і чекає їх завершення.
    // Повертає залишок після виконання обох операцій.
    static int runReservationScenario(Inventory inv, int amount) throws InterruptedException {
        Thread t1 = new Thread(() -> inv.reserve(amount));
        Thread t2 = new Thread(() -> inv.reserve(amount));

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        return inv.available();
    }

    // Один раунд стрес-тесту: повертає true, якщо залишок став менше нуля
    static boolean isInvariantViolated() throws InterruptedException {
        UnsafeInventory inv = new UnsafeInventory(100);
        int left = runReservationScenario(inv, 60);
        return left < 0; // інваріант: available >= 0
    }


    public static void main(String[] args) throws InterruptedException {


        //        ЗАВДАННЯ 1: Паралельний звіт по замовленнях

        System.out.println("Завдання 1: Паралельний звіт      ");

        List<Order> orders = List.of(
                new Order(1, 15000),
                new Order(2, 43000),
                new Order(3, 8500),
                new Order(4, 27000),
                new Order(5, 63000)
        );

        // Масиви-контейнери для збереження результату з лямбди
        long[] sum = {0};
        int[] max = {0};

        // Задача 1: обчислення загальної суми
        Runnable calcSum = () -> {
            long total = 0;
            for (Order o : orders) total += o.totalCents();
            sum[0] = total;
            System.out.println("  [" + Thread.currentThread().getName() + "] Сума: " + total + " коп.");
        };

        // Задача 2: пошук максимального значення
        Runnable calcMax = () -> {
            int maximum = Integer.MIN_VALUE;
            for (Order o : orders) {
                if (o.totalCents() > maximum) maximum = o.totalCents();
            }
            max[0] = maximum;
            System.out.println("  [" + Thread.currentThread().getName() + "] Максимум: " + maximum + " коп.");
        };

        // Паралельний запуск обох задач
        runAndWait(List.of(calcSum, calcMax));

        System.out.println("─── Результати ───────────────────────────");
        System.out.printf("  Загальна сума:        %.2f грн%n", sum[0] / 100.0);
        System.out.printf("  Найбільше замовлення: %.2f грн%n", max[0] / 100.0);


        //         ЗАВДАННЯ 2: Резервація складу


        System.out.println("Завдання 2: Резервація складу ");

        System.out.println("─── Демонстрація (1 запуск) ───────────────");

        UnsafeInventory unsafe = new UnsafeInventory(100);
        int leftUnsafe = runReservationScenario(unsafe, 60);

        System.out.println("  UnsafeInventory       залишок: " + leftUnsafe +
                (leftUnsafe < 0
                        ? "  ← ПОРУШЕННЯ!"
                        : "  (помилка не проявилась цього разу)"));

        SynchronizedInventory safe = new SynchronizedInventory(100);
        int leftSafe = runReservationScenario(safe, 60);

        System.out.println("  SynchronizedInventory залишок: " + leftSafe +
                "  ← завжди коректно");

        System.out.println("─── Стрес-тест (500 запусків) ────────────");

        int rounds = 500;
        int violations = 0;

        for (int i = 0; i < rounds; i++) {
            if (isInvariantViolated()) violations++;
        }

        System.out.printf("  Порушень: %d / %d (%.1f%%)%n",
                violations, rounds, violations * 100.0 / rounds);


        //  ЗАВДАННЯ 3: Переказ без deadlock

        System.out.println("Завдання 3: Переказ без deadlock");

        Account acc1 = new Account(1, 1000);
        Account acc2 = new Account(2, 1000);

        System.out.println("─── До переказів ─────────────────────────");
        System.out.println("  A1: " + acc1.getBalance());
        System.out.println("  A2: " + acc2.getBalance());

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                TransferService.transfer(acc1, acc2, 100);
            }
        }, "T1");

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                TransferService.transfer(acc2, acc1, 50);
            }
        }, "T2");

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("─── Після переказів ──────────────────────");
        System.out.println("  A1: " + acc1.getBalance());
        System.out.println("  A2: " + acc2.getBalance());
        System.out.println("  Разом: " + (acc1.getBalance() + acc2.getBalance()));


        // ║         ЗАВДАННЯ 4: Виробник / Споживач                    ║

        System.out.println(" Завдання 4: Producer / Consumer  ");

        TicketQueue queue = new TicketQueue();
        ConcurrentHashMap<String, Integer> stats = new ConcurrentHashMap<>();

        List<SupportTicket> tickets = List.of(
                new SupportTicket(1, "Anna", "login"),
                new SupportTicket(2, "Oleh", "payment"),
                new SupportTicket(3, "Ira", "login"),
                new SupportTicket(4, "Max", "delivery"),
                new SupportTicket(5, "Sofia", "payment")
        );

        int consumers = 2;

        Thread producer = new Thread(
                new TicketProducer(queue, tickets, consumers),
                "producer"
        );

        Thread c1 = new Thread(new TicketConsumer(queue, stats), "C1");
        Thread c2 = new Thread(new TicketConsumer(queue, stats), "C2");

        producer.start();
        c1.start();
        c2.start();

        producer.join();
        c1.join();
        c2.join();

        System.out.println("─── Статистика ───────────────────────────");
        for (var e : stats.entrySet()) {
            System.out.println("  " + e.getKey() + " -> " + e.getValue());
        }
    }
}
