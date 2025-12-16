package narxoz;

import narxoz.Student;

public class Main {
    public static void main(String[] args) {

            Phone p1 = new Phone("iPhone", "15 Pro", 1200);
            Phone p2 = new Phone("Samsung", "A55", 650);
            Phone p3 = new Phone("Xiaomi", "Redmi 12", 250);

            p1.displayInfo();
            System.out.println();
            p2.displayInfo();
            System.out.println();
            p3.displayInfo();
        }}