package narxoz;

public class Phone {

        private String name;
        private String model;
        private int price; // Цена в долларах, согласно условию

        // Конструкторы
        public Phone() {
        }

        public Phone(String name, String model) {
            this.name = name;
            this.model = model;
        }

        public Phone(String name, String model, int price) {
            this.name = name;
            this.model = model;
            this.price = price;
        }

        // Геттеры и сеттеры
        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getModel() {
            return model;
        }

        public void setModel(String model) {
            this.model = model;
        }

        public int getPrice() {
            return price;
        }

        public void setPrice(int price) {
            this.price = price;
        }

        // Новый метод: категория телефона
        public String getCategory() {
            if (price > 1000) {
                return "TOP";
            } else if (price >= 500 && price <= 1000) {
                return "MEDIUM";
            } else {
                return "SIMPLE";
            }
        }

        // Метод для вывода информации
        public void displayInfo() {
            System.out.println("Название: " + name);
            System.out.println("Модель: " + model);
            System.out.println("Цена: " + price + "$");
            System.out.println("Категория: " + getCategory());
        }
}
