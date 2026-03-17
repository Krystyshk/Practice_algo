public class Main {
    public static void main(String[] args) {

        // --- Car + Engine ---
        Car car = new Car("BMW");

        Car.Engine engine = car.spec();

        engine.printInfo();

        // --- Library + Book ---
        Library library = new Library("НаУКМА");

        // створення inner класу
        Library.Book book = library.new Book("Java Basics", "John Smith");

        System.out.println(book.bookLabel());
    }
}