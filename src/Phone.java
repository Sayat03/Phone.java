public class Phone {
    String name;
    String model;
    int price;

    // Пустой конструктор (no-arg) Чтобы создавать объект без передачи значений
    Phone() {
        name = "Prostoi";
        model = "Unknown";
        price = 0;
    }

    // Параметрлі конструктор
    Phone(String sayat, String madik4ort, int price) {
        this.name = sayat;
        this.model = madik4ort;
        this.price = price;
    }

    // Метод getData() — возвращает строку с данными телефона
    public String getData() {
        return name + " - " + model + " for " + price + " KZT";
    }
}
