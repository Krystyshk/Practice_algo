public class Library {
    String name;

    // Конструктор
    public Library(String name) {
        this.name = name;
    }

    // Inner клас Book
    class Book {

        String title;
        String author;

        // Конструктор
        public Book(String title, String author) {
            this.title = title;
            this.author = author;
        }

        // Метод формує рядок з назвою бібліотеки
        public String bookLabel() {
            // inner клас має доступ до поля name зовнішнього класу
            return "Книга: " + title + " (" + author + "), Бібліотека: " + name;
        }
    }
}