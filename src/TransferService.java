public class TransferService {

    public static void transfer(Account from, Account to, int amount) {
        Account first;
        Account second;

        if (from.getId() < to.getId()) {
            first = from;
            second = to;
        } else if (from.getId() > to.getId()) {
            first = to;
            second = from;
        } else {
            first = from;
            second = to;
        }

        synchronized (first) {
            synchronized (second) {
                if (from.getBalance() >= amount) {
                    from.withdraw(amount);
                    to.deposit(amount);

                    System.out.println("[" + Thread.currentThread().getName() + "] Перевод "
                            + amount + " с аккаунта " + from.getId()
                            + " на аккаунт " + to.getId());
                } else {
                    System.out.println("[" + Thread.currentThread().getName() + "] Недостаточно средств на аккаунте "
                            + from.getId());
                }
            }
        }
    }
}