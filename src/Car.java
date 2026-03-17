public class Car {

    // Поле моделі авто
    String model;

    // Конструктор
    public Car(String model) {
        this.model = model;
    }

    // Static nested клас Engine
    static class Engine {

        // Потужність двигуна
        int horsepower;

        // Конструктор
        public Engine(int horsepower) {
            this.horsepower = horsepower;
        }

        // Метод для виводу інформації
        public void printInfo() {
            System.out.println("Потужність двигуна: " + horsepower);
        }
    }


    public Engine spec() {
        // створюємо новий двигун
        return new Engine(150);
    }
}