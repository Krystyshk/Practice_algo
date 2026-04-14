public class UnsafeInventory implements Inventory {

    // Поточний залишок на складі
    private int stock;

    public UnsafeInventory(int initial) {
        this.stock = initial;
    }

    @Override
    public boolean reserve(int amount) {
        if (stock >= amount) {   // ← крок 1: перевірка
            stock -= amount;     // ← крок 2: списання (між 1 і 2 може влізти інший потік)
            return true;
        }
        return false;
    }

    @Override
    public int available() {
        return stock;
    }
}
