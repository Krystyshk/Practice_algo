import java.util.concurrent.locks.ReentrantLock;
public class SynchronizedInventory implements Inventory {

    private int stock;
    private final ReentrantLock lock = new ReentrantLock();

    public SynchronizedInventory(int initial) {
        this.stock = initial;
    }

    @Override
    public boolean reserve(int amount) {
        lock.lock(); // Потік бере лок. Якщо лок вже зайнятий — потік чекає тут.
        try {
            // Всередині блоку try тільки один потік може виконувати цей код.
            // Перевірка і списання відбуваються як одна атомарна операція — race condition неможлива.
            if (stock >= amount) {
                stock -= amount;
                return true;
            }
            return false;
        } finally {
            // finally гарантує що лок звільниться навіть якщо виникне виключення.
            // Без цього — deadlock: інші потоки чекатимуть вічно.
            lock.unlock();
        }
    }

    @Override
    public int available() {
        // Навіть читання блокуємо — щоб не прочитати значення в момент запису іншим потоком
        lock.lock();
        try {
            return stock;
        } finally {
            lock.unlock();
        }
    }
}

